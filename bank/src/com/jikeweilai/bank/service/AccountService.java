package com.jikeweilai.bank.service;

import com.jikeweilai.bank.dto.AccountDTO;
import com.jikeweilai.bank.entity.Account;
import com.jikeweilai.bank.entity.Tran;

public interface AccountService {
    /**
     * 转账的核心业务方法
     * @param accountDTO
     * @return
     */
    Tran transfer(AccountDTO accountDTO);
}
