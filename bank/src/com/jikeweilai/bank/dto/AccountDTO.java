package com.jikeweilai.bank.dto;

import java.math.BigDecimal;

//数据传输对象：表单提交数据给后端之后，后端使用该对象接受表单提交的数据。
public class AccountDTO {
    private String fromAccount;
    private String toAccount;
    //财务软件要使用BigDecimal，避免使用Double
    private BigDecimal amount;

    @Override
    public String toString() {
        return "AccountDTO{" +
                "fromAccount='" + fromAccount + '\'' +
                ", toAccount='" + toAccount + '\'' +
                ", amount=" + amount +
                '}';
    }

    public AccountDTO() {
    }

    public AccountDTO(String fromAccount, String toAccount, BigDecimal amount) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
