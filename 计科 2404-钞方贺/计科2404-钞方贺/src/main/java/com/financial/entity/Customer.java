/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
 */

        // 这个地方的逻辑有点复杂，需要仔细理解
package com.financial.entity;

import java.time.LocalDateTime;

// 实体类：对应数据库中的Customer表
public class Customer {
    private Integer customerId;
    private String customerName;
    private String idCard;
    private String phone;
    private String email;
    private String loginPassword;
    private LocalDateTime createTime;

    // getCustomerId方法

    public Integer getCustomerId() { return customerId; }
    // setCustomerId方法

    public void setCustomerId(Integer customerId) { this.customerId = customerId; }
    // getCustomerName方法

    public String getCustomerName() { return customerName; }
    // setCustomerName方法

    public void setCustomerName(String customerName) { this.customerName = customerName; }
    // getIdCard方法

    public String getIdCard() { return idCard; }
    // setIdCard方法

    public void setIdCard(String idCard) { this.idCard = idCard; }
    // getPhone方法

    public String getPhone() { return phone; }
    // setPhone方法

    public void setPhone(String phone) { this.phone = phone; }
    // getEmail方法

    public String getEmail() { return email; }
    // setEmail方法

    public void setEmail(String email) { this.email = email; }
    // getLoginPassword方法

    public String getLoginPassword() { return loginPassword; }
    // setLoginPassword方法

    public void setLoginPassword(String loginPassword) { this.loginPassword = loginPassword; }
    // getCreateTime方法

    public LocalDateTime getCreateTime() { return createTime; }
    // setCreateTime方法

    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}
