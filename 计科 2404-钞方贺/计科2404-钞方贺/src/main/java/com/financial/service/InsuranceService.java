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
import com.financial.entity.Insurance;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.InsuranceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
// 服务类：实现Insurance的业务逻辑
public class InsuranceService {
    private final InsuranceMapper insuranceMapper;
    private final AssetMapper assetMapper;

    // InsuranceService方法

    public InsuranceService(InsuranceMapper insuranceMapper, AssetMapper assetMapper) {
        this.insuranceMapper = insuranceMapper;
        this.assetMapper = assetMapper;
    }

    // 查询所有记录

    public List<Insurance> findAll() {
        return insuranceMapper.findAll();
    }

    // 根据 ID 查询

    public Insurance findById(Integer id) {
        return insuranceMapper.findById(id);
    }

    @Transactional
    // 购买产品

    public boolean purchase(Integer customerId, Integer insuranceId) {
        Insurance insurance = insuranceMapper.findById(insuranceId);
        if (insurance == null || "下架".equals(insurance.getStatus())) {
            return false;
        }
        Asset asset = new Asset();
        asset.setCustomerId(customerId);
        asset.setProductType("保险");
        asset.setProductId(insuranceId);
        asset.setQuantity(1);
        asset.setAmount(insurance.getAmount());
        assetMapper.insert(asset);
        return true;
    }

    // updateStatus方法

    public int updateStatus(Integer insuranceId, String status) {
        return insuranceMapper.updateStatus(insuranceId, status);
    }
}
