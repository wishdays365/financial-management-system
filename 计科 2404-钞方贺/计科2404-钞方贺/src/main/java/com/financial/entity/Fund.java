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

// 实体类：对应数据库中的Fund表
public class Fund {
    private Integer fundId;
    private String fundName;
    private String fundType;
    private String riskLevel;
    private String fundManager;
    private String status;

    // getFundId方法

    public Integer getFundId() { return fundId; }
    // setFundId方法

    public void setFundId(Integer fundId) { this.fundId = fundId; }
    // getFundName方法

    public String getFundName() { return fundName; }
    // setFundName方法

    public void setFundName(String fundName) { this.fundName = fundName; }
    // getFundType方法

    public String getFundType() { return fundType; }
    // setFundType方法

    public void setFundType(String fundType) { this.fundType = fundType; }
    // getRiskLevel方法

    public String getRiskLevel() { return riskLevel; }
    // setRiskLevel方法

    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    // getFundManager方法

    public String getFundManager() { return fundManager; }
    // setFundManager方法

    public void setFundManager(String fundManager) { this.fundManager = fundManager; }
    // getStatus方法

    public String getStatus() { return status; }
    // setStatus方法

    public void setStatus(String status) { this.status = status; }
}
