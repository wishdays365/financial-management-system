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

// 实体类：对应数据库中的Insurance表
public class Insurance {
    private Integer insuranceId;
    private String insuranceName;
    private String targetGroup;
    private String coverageItems;
    private BigDecimal amount;
    private Integer termYears;
    private String status;

    // getInsuranceId方法

    public Integer getInsuranceId() { return insuranceId; }
    // setInsuranceId方法

    public void setInsuranceId(Integer insuranceId) { this.insuranceId = insuranceId; }
    // getInsuranceName方法

    public String getInsuranceName() { return insuranceName; }
    // setInsuranceName方法

    public void setInsuranceName(String insuranceName) { this.insuranceName = insuranceName; }
    // getTargetGroup方法

    public String getTargetGroup() { return targetGroup; }
    // setTargetGroup方法

    public void setTargetGroup(String targetGroup) { this.targetGroup = targetGroup; }
    // getCoverageItems方法

    public String getCoverageItems() { return coverageItems; }
    // setCoverageItems方法

    public void setCoverageItems(String coverageItems) { this.coverageItems = coverageItems; }
    // getAmount方法

    public BigDecimal getAmount() { return amount; }
    // setAmount方法

    public void setAmount(BigDecimal amount) { this.amount = amount; }
    // getTermYears方法

    public Integer getTermYears() { return termYears; }
    // setTermYears方法

    public void setTermYears(Integer termYears) { this.termYears = termYears; }
    // getStatus方法

    public String getStatus() { return status; }
    // setStatus方法

    public void setStatus(String status) { this.status = status; }
}
