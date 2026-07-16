package com.financial.entity;

public class Fund {
    private Integer fundId;
    private String fundName;
    private String fundType;
    private String riskLevel;
    private String fundManager;
    private String status;

    public Integer getFundId() { return fundId; }
    public void setFundId(Integer fundId) { this.fundId = fundId; }
    public String getFundName() { return fundName; }
    public void setFundName(String fundName) { this.fundName = fundName; }
    public String getFundType() { return fundType; }
    public void setFundType(String fundType) { this.fundType = fundType; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public String getFundManager() { return fundManager; }
    public void setFundManager(String fundManager) { this.fundManager = fundManager; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
