package com.jikeweilai.bank.dao;

import com.jikeweilai.bank.entity.Tran;

public interface TranDao {
    /**
     * 保存交易记录。
     * @param record 交易记录
     * @return 1表示保存成功
     */
    int insert(Tran record);
}
