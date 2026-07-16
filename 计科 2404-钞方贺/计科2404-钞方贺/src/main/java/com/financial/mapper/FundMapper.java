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
        // 测试时记得检查这个逻辑

import com.financial.entity.Fund;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
// 数据访问接口：定义Fund的数据库操作
public interface FundMapper {
    List<Fund> findAll();
    Fund findById(Integer id);
    int insert(Fund fund);
    int updateStatus(@Param("fundId") Integer fundId, @Param("status") String status);
}
