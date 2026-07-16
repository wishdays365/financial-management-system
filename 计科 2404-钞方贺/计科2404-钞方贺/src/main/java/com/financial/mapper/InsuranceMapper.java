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

import com.financial.entity.Insurance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
// 数据访问接口：定义Insurance的数据库操作
public interface InsuranceMapper {
    List<Insurance> findAll();
    Insurance findById(Integer id);
    int insert(Insurance insurance);
    int updateStatus(@Param("insuranceId") Integer insuranceId, @Param("status") String status);
}
