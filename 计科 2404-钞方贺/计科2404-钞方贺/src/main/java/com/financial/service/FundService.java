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
import com.financial.entity.Fund;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.FundMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
// 服务类：实现Fund的业务逻辑
public class FundService {
    private final FundMapper fundMapper;
    private final AssetMapper assetMapper;

    // FundService方法

    public FundService(FundMapper fundMapper, AssetMapper assetMapper) {
        this.fundMapper = fundMapper;
        this.assetMapper = assetMapper;
    }

    // 查询所有记录

    public List<Fund> findAll() {
        return fundMapper.findAll();
    }

    // 根据 ID 查询

    public Fund findById(Integer id) {
        return fundMapper.findById(id);
    }

    @Transactional
    // 购买产品

    public boolean purchase(Integer customerId, Integer fundId, Integer quantity, BigDecimal amount) {
        Fund fund = fundMapper.findById(fundId);
        if (fund == null || "下架".equals(fund.getStatus())) {
            return false;
        }
        Asset asset = new Asset();
        asset.setCustomerId(customerId);
        asset.setProductType("基金");
        asset.setProductId(fundId);
        asset.setQuantity(quantity);
        asset.setAmount(amount);
        assetMapper.insert(asset);
        return true;
    }

    // updateStatus方法

    public int updateStatus(Integer fundId, String status) {
        return fundMapper.updateStatus(fundId, status);
    }
}
