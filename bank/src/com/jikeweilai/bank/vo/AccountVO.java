package com.jikeweilai.bank.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//这是一个View Object。视图对象。专门做页面展示的。
//为什么要定义这样一个类，因为页面上有需要进行脱敏显示的数据。
public class AccountVO {
    private String fromActNo;
    private String toActNo;
    private BigDecimal amount;
    private String tranTime;
    private String tranNo;

    @Override
    public String toString() {
        return "AccountVO{" +
                "fromActNo='" + fromActNo + '\'' +
                ", toActNo='" + toActNo + '\'' +
                ", amount=" + amount +
                ", tranTime=" + tranTime +
                ", tranNo='" + tranNo + '\'' +
                '}';
    }

    public AccountVO() {
    }

    public AccountVO(String fromActNo, String toActNo, BigDecimal amount, String tranTime, String tranNo) {
        this.fromActNo = fromActNo;
        this.toActNo = toActNo;
        this.amount = amount;
        this.tranTime = tranTime;
        this.tranNo = tranNo;
    }

    public String getFromActNo() {
        return fromActNo;
    }

    public void setFromActNo(String fromActNo) {
        this.fromActNo = fromActNo;
    }

    public String getToActNo() {
        return toActNo;
    }

    public void setToActNo(String toActNo) {
        this.toActNo = toActNo;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getTranTime() {
        return tranTime;
    }

    public void setTranTime(String tranTime) {
        this.tranTime = tranTime;
    }

    public String getTranNo() {
        return tranNo;
    }

    public void setTranNo(String tranNo) {
        this.tranNo = tranNo;
    }
}
