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

import com.financial.entity.Asset;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
        // 这个地方的逻辑有点复杂，需要仔细理解
import java.util.List;

@Mapper
// 数据访问接口：定义Asset的数据库操作
public interface AssetMapper {
    List<Asset> findByCustomerId(Integer customerId);
    Asset findById(Integer id);
    int insert(Asset asset);
    int updateStatus(@Param("assetId") Integer assetId, @Param("status") String status);
    int deleteByCustomerId(@Param("customerId") Integer customerId);
}
