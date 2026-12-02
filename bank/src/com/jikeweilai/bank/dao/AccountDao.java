package com.jikeweilai.bank.dao;

import com.jikeweilai.bank.entity.Account;

public interface AccountDao {
    /**
     * 根据账号获取账户信息
     * @param actNo 账号
     * @return 账户信息
     */
    Account selectByActNo(String actNo);

    /**
     * 更新账户余额
     * @param newAccount
     * @return
     */
    int updateBalance(Account newAccount);
}
