/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
 */

package com.financial.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

// 实体类：对应数据库中的BankCard表
public class BankCard {
    private String cardId;
    private Integer customerId;
    private String cardType;
    private LocalDate openDate;
    private BigDecimal balance;

    // getCardId方法

    public String getCardId() { return cardId; }
    // setCardId方法

    public void setCardId(String cardId) { this.cardId = cardId; }
    // getCustomerId方法

    public Integer getCustomerId() { return customerId; }
    // setCustomerId方法

    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    // getCardType方法

    public String getCardType() { return cardType; }
    // setCardType方法

    public void setCardType(String cardType) { this.cardType = cardType; }
    // getOpenDate方法

    public LocalDate getOpenDate() { return openDate; }
    // setOpenDate方法

    public void setOpenDate(LocalDate openDate) { this.openDate = openDate; }
    // getBalance方法

    public BigDecimal getBalance() { return balance; }
    // setBalance方法

    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
