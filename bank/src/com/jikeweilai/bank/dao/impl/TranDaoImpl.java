package com.jikeweilai.bank.dao.impl;

import com.jikeweilai.bank.common.exception.DataAccessException;
import com.jikeweilai.bank.common.util.DbUtils;
import com.jikeweilai.bank.dao.TranDao;
import com.jikeweilai.bank.entity.Tran;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class TranDaoImpl implements TranDao {
    private static final Logger logger = LoggerFactory.getLogger(TranDaoImpl.class);

    @Override
    public int insert(Tran record) {
        try{
            Connection conn = DbUtils.getConnection();
            String sql = "insert into t_tran(from_act_no,to_act_no,amount,tran_time,tran_no) values(?,?,?,?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, record.getFromActNo());
                ps.setString(2, record.getToActNo());
                ps.setBigDecimal(3, record.getAmount());
                ps.setTimestamp(4, Timestamp.valueOf(record.getTranTime()));
                ps.setString(5, record.getTranNo());
                return ps.executeUpdate();
            }
        }catch(Exception e){
            e.printStackTrace();
            logger.error("保存转账记录错误：转出账号{}，转入账号{}，转账金额{}，转账时间{}，交易流水号{}",record.getFromActNo(),record.getToActNo(),record.getAmount(),record.getTranTime(),record.getTranNo());
            throw new DataAccessException("保存转账记录错误",e);
        }
    }
}
