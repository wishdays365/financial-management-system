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

import com.financial.entity.FinancialProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
// 数据访问接口：定义FinancialProduct的数据库操作
public interface FinancialProductMapper {
    List<FinancialProduct> findAll();
    FinancialProduct findById(Integer id);
    int insert(FinancialProduct product);
    int updateStatus(@Param("productId") Integer productId, @Param("status") String status);
}
