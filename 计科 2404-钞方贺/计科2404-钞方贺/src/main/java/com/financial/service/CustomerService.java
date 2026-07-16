/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
 */

package com.financial.service;

import com.financial.entity.Customer;
import com.financial.mapper.CustomerMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
// 服务类：实现Customer的业务逻辑
public class CustomerService {
    private final CustomerMapper customerMapper;

    // CustomerService方法

    public CustomerService(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    // 根据 ID 查询

    public Customer findById(Integer id) {
        return customerMapper.findById(id);
    }

    // findByPhone方法

    public Customer findByPhone(String phone) {
        return customerMapper.findByPhone(phone);
    }

    // 查询所有记录

    public List<Customer> findAll() {
        return customerMapper.findAll();
    }

    // 用户注册

    public int register(Customer customer) {
        return customerMapper.insert(customer);
    }

    // 更新记录

    public int update(Customer customer) {
        return customerMapper.update(customer);
    }

    // 删除记录

    public int deleteById(Integer id) {
        return customerMapper.deleteById(id);
    }

    // 用户登录验证

    public Customer login(String phone, String password) {
        Customer customer = customerMapper.findByPhone(phone);
        if (customer != null && customer.getLoginPassword().equals(password)) {
            return customer;
        }
        return null;
    }
}
