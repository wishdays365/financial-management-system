package com.financial.entity;

import java.math.BigDecimal;

public class Insurance {
    private Integer insuranceId;
    private String insuranceName;
    private String targetGroup;
    private String coverageItems;
    private BigDecimal amount;
    private Integer termYears;
    private String status;

    public Integer getInsuranceId() { return insuranceId; }
    public void setInsuranceId(Integer insuranceId) { this.insuranceId = insuranceId; }
    public String getInsuranceName() { return insuranceName; }
    public void setInsuranceName(String insuranceName) { this.insuranceName = insuranceName; }
    public String getTargetGroup() { return targetGroup; }
    public void setTargetGroup(String targetGroup) { this.targetGroup = targetGroup; }
    public String getCoverageItems() { return coverageItems; }
    public void setCoverageItems(String coverageItems) { this.coverageItems = coverageItems; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Integer getTermYears() { return termYears; }
    public void setTermYears(Integer termYears) { this.termYears = termYears; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
