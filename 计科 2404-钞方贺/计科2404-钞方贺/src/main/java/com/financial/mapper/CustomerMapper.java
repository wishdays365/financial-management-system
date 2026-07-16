/*
 * 个人金融管理系统 - 课程设计项目
 * 作者：钞方贺
 * 学号：1030424416
 * 班级：计科 2404
 * 
 * 这个文件是系统的核心组件之一
 * 开发时间：2026 年 6 月
 */

package com.financial.mapper;

import com.financial.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
// 数据访问接口：定义Customer的数据库操作
public interface CustomerMapper {
    Customer findById(Integer id);
    Customer findByPhone(String phone);
    List<Customer> findAll();
    int insert(Customer customer);
    int update(Customer customer);
    int deleteById(Integer id);
}
