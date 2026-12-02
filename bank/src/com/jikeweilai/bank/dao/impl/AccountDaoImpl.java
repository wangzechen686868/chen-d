package com.jikeweilai.bank.dao.impl;

import com.jikeweilai.bank.common.exception.DataAccessException;
import com.jikeweilai.bank.common.util.DbUtils;
import com.jikeweilai.bank.dao.AccountDao;
import com.jikeweilai.bank.entity.Account;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDaoImpl implements AccountDao {
    //定义一个日志记录器
    private static final Logger logger = LoggerFactory.getLogger(AccountDaoImpl.class);

    @Override
    public Account selectByActNo(String actNo) {
        Account account = null;
        try{
            //DAO中的Connection对象不能关闭。
            Connection conn = DbUtils.getConnection();
            String sql = "select id,balance from t_act where act_no = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, actNo);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        //把结果集中的数据封装为一个账户对子昂并返回。
                        account = new Account(rs.getInt("id"), actNo, rs.getBigDecimal("balance"));
                    }
                }
            }

        }catch(Exception e){
            e.printStackTrace();
            //记录日志【注意{}是一个占位符】
            logger.error("根据账号{}查询账户信息异常",actNo);
            //将异常转化成自定义的数据访问异常，并上抛，千万不要吞没异常。
            throw new DataAccessException("根据账号"+actNo+"查询账号信息异常",e);
        }
        return account;
    }

    @Override
    public int updateBalance(Account newAccount) {
        try{
            Connection conn = DbUtils.getConnection();
            String sql = "update t_act set balance = ? where act_no = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setBigDecimal(1,newAccount.getBalance());
                ps.setString(2,newAccount.getActNo());
                return ps.executeUpdate();
            }
        }catch(Exception e){
            e.printStackTrace();
            logger.error("跟新账户{}余额异常",newAccount.getActNo());
            throw new DataAccessException("跟新账户"+newAccount.getActNo()+"余额异常",e);
        }
    }
}























