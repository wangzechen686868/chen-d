package com.jikeweilai.bank.service.impl;


import com.jikeweilai.bank.common.exception.BusinessException;
import com.jikeweilai.bank.common.exception.DataAccessException;
import com.jikeweilai.bank.common.util.DbUtils;
import com.jikeweilai.bank.common.util.TranNoGenerator;
import com.jikeweilai.bank.dao.AccountDao;
import com.jikeweilai.bank.dao.TranDao;
import com.jikeweilai.bank.dao.impl.AccountDaoImpl;
import com.jikeweilai.bank.dao.impl.TranDaoImpl;
import com.jikeweilai.bank.dto.AccountDTO;
import com.jikeweilai.bank.entity.Account;
import com.jikeweilai.bank.entity.Tran;
import com.jikeweilai.bank.service.AccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class AccountServiceImpl implements AccountService {
    private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);
    private AccountDao accountDao = new AccountDaoImpl();
    private TranDao tranDao = new TranDaoImpl();

    @Override
    public Tran transfer(AccountDTO accountDTO) {
        //记录业务节点
        logger.info("开始转账，从{}向{}转账{}元", accountDTO.getFromAccount(), accountDTO.getToAccount(), accountDTO.getAmount());
        Tran tran = null;
        Connection conn = null;
        try {
            conn = DbUtils.getConnection();
            //开始事务（关闭自动提交机制）
            conn.setAutoCommit(false);
            //执行核心业务
            //1.查询转出账户的信息，判断余额是否充足
            Account fromAct = accountDao.selectByActNo(accountDTO.getFromAccount());
            if(fromAct.getBalance().compareTo(accountDTO.getAmount()) < 0){
                logger.warn("{}转账余额不足",accountDTO.getFromAccount());
                throw new BusinessException("BALANCE_NOT_ENOUGH","账户余额不足");
            }
            //2.查询转入账户的信息
            Account toAct = accountDao.selectByActNo(accountDTO.getToAccount());
            //3.更新转出账户的信息
            fromAct.setBalance(fromAct.getBalance().subtract(accountDTO.getAmount()));
            int count = accountDao.updateBalance(fromAct);
            if(count !=1){
                logger.warn("更新转出账户余额失败");
                throw new BusinessException("BALANCE_NOT_ENOUGH","更新转出账户余额失败");
            }
            //4.更新转入账户的信息
            toAct.setBalance(toAct.getBalance().add(accountDTO.getAmount()));//内存中的Java对象的属性更新了，但数据库没有更新
            count += accountDao.updateBalance(toAct);
            if(count !=2){
                logger.warn("更新转入账户余额失败");
                throw new BusinessException("BALANCE_UPDATE_FAIL","更新转入账户余额失败");
            }
            //5.保存转账记录
            String tranNo = TranNoGenerator.generate();
            tran = new Tran(accountDTO.getFromAccount(),accountDTO.getToAccount(),accountDTO.getAmount(), LocalDateTime.now(),tranNo);
            count += tranDao.insert(tran);
            if(count !=3){
                logger.warn("保存转账记录失败");
                throw new BusinessException("INSERT_TRAN_FAIL","保存转账记录失败");
            }

            //提交事务
            conn.commit();
            logger.info("转账成功，从{}向{}转账{}元", accountDTO.getFromAccount(), accountDTO.getToAccount(), accountDTO.getAmount());

        }catch (SQLException e){
            logger.error("数据库操作异常");
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
            throw new DataAccessException("数据库操作异常");
        }
        catch (Exception e) {

            //手动回滚事务（因为要手动回滚事务，因此不太建议使用try-with-resource语法）
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
            e.printStackTrace();
            throw e;
        } finally {
            //关闭数据库连接
            DbUtils.closeConnection(conn);
        }
        return tran;
    }
}
