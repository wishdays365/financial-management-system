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
import java.time.LocalDateTime;

// 实体类：对应数据库中的Asset表
public class Asset {
    private Integer assetId;
    private Integer customerId;
    private String productType;
    private Integer productId;
    private Integer quantity;
    private BigDecimal amount;
    private BigDecimal income;
    private String status;
    private LocalDateTime purchaseTime;
    private String productName;

    // getAssetId方法

    public Integer getAssetId() { return assetId; }
    // setAssetId方法

    public void setAssetId(Integer assetId) { this.assetId = assetId; }
    // getCustomerId方法

    public Integer getCustomerId() { return customerId; }
    // setCustomerId方法

    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    // getProductType方法

    public String getProductType() { return productType; }
    // setProductType方法

    public void setProductType(String productType) { this.productType = productType; }
    // getProductId方法

    public Integer getProductId() { return productId; }
    // setProductId方法

    public void setProductId(Integer productId) { this.productId = productId; }
    // getQuantity方法

    public Integer getQuantity() { return quantity; }
    // setQuantity方法

    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    // getAmount方法

    public BigDecimal getAmount() { return amount; }
    // setAmount方法

    public void setAmount(BigDecimal amount) { this.amount = amount; }
    // getIncome方法

    public BigDecimal getIncome() { return income; }
    // setIncome方法

    public void setIncome(BigDecimal income) { this.income = income; }
    // getStatus方法

    public String getStatus() { return status; }
    // setStatus方法

    public void setStatus(String status) { this.status = status; }
    // getPurchaseTime方法

    public LocalDateTime getPurchaseTime() { return purchaseTime; }
    // setPurchaseTime方法

    public void setPurchaseTime(LocalDateTime purchaseTime) { this.purchaseTime = purchaseTime; }
    // getProductName方法

    public String getProductName() { return productName; }
    // setProductName方法

    public void setProductName(String productName) { this.productName = productName; }
}
