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
import com.financial.entity.FinancialProduct;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.FinancialProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
// 服务类：实现FinancialProduct的业务逻辑
public class FinancialProductService {
    private final FinancialProductMapper productMapper;
    private final AssetMapper assetMapper;

    // FinancialProductService方法

    public FinancialProductService(FinancialProductMapper productMapper, AssetMapper assetMapper) {
        this.productMapper = productMapper;
        this.assetMapper = assetMapper;
    }

    // 查询所有记录

    public List<FinancialProduct> findAll() {
        return productMapper.findAll();
    }

    // 根据 ID 查询

    public FinancialProduct findById(Integer id) {
        return productMapper.findById(id);
    }

    @Transactional
    // 购买产品

    public boolean purchase(Integer customerId, Integer productId, Integer quantity) {
        FinancialProduct product = productMapper.findById(productId);
        if (product == null || "下架".equals(product.getStatus())) {
            return false;
        }
        Asset asset = new Asset();
        asset.setCustomerId(customerId);
        asset.setProductType("理财");
        asset.setProductId(productId);
        asset.setQuantity(quantity);
        asset.setAmount(product.getMinAmount().multiply(java.math.BigDecimal.valueOf(quantity)));
        assetMapper.insert(asset);
        return true;
    }

    // updateStatus方法

    public int updateStatus(Integer productId, String status) {
        return productMapper.updateStatus(productId, status);
    }
}
