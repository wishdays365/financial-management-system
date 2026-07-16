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

import com.financial.entity.Asset;
import com.financial.mapper.AssetMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
// 服务类：实现Asset的业务逻辑
public class AssetService {
    private final AssetMapper assetMapper;

    // AssetService方法

    public AssetService(AssetMapper assetMapper) {
        this.assetMapper = assetMapper;
    }

    // findByCustomerId方法

    public List<Asset> findByCustomerId(Integer customerId) {
        return assetMapper.findByCustomerId(customerId);
    }

    // 根据 ID 查询

    public Asset findById(Integer id) {
        return assetMapper.findById(id);
    }

    // updateStatus方法

    public int updateStatus(Integer assetId, String status) {
        return assetMapper.updateStatus(assetId, status);
    }
}
