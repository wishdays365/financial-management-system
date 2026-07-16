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

// 实体类：对应数据库中的FinancialProduct表
public class FinancialProduct {
    private Integer productId;
    private String productName;
    private String description;
    private BigDecimal minAmount;
    private Integer termYears;
    private BigDecimal annualRate;
    private String status;

    // getProductId方法

    public Integer getProductId() { return productId; }
    // setProductId方法

    public void setProductId(Integer productId) { this.productId = productId; }
    // getProductName方法

    public String getProductName() { return productName; }
    // setProductName方法

    public void setProductName(String productName) { this.productName = productName; }
    // getDescription方法

    public String getDescription() { return description; }
    // setDescription方法

    public void setDescription(String description) { this.description = description; }
    // getMinAmount方法

    public BigDecimal getMinAmount() { return minAmount; }
    // setMinAmount方法

    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }
    // getTermYears方法

    public Integer getTermYears() { return termYears; }
    // setTermYears方法

    public void setTermYears(Integer termYears) { this.termYears = termYears; }
    // getAnnualRate方法

    public BigDecimal getAnnualRate() { return annualRate; }
    // setAnnualRate方法

    public void setAnnualRate(BigDecimal annualRate) { this.annualRate = annualRate; }
    // getStatus方法

    public String getStatus() { return status; }
    // setStatus方法

    public void setStatus(String status) { this.status = status; }
}
