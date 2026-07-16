package com.financial.entity;

import java.math.BigDecimal;

public class FinancialProduct {
    private Integer productId;
    private String productName;
    private String description;
    private BigDecimal minAmount;
    private Integer termYears;
    private BigDecimal annualRate;
    private String status;

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }
    public Integer getTermYears() { return termYears; }
    public void setTermYears(Integer termYears) { this.termYears = termYears; }
    public BigDecimal getAnnualRate() { return annualRate; }
    public void setAnnualRate(BigDecimal annualRate) { this.annualRate = annualRate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
