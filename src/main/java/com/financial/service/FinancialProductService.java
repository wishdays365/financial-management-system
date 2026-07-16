package com.financial.service;

import com.financial.entity.Asset;
import com.financial.entity.FinancialProduct;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.FinancialProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FinancialProductService {
    private final FinancialProductMapper productMapper;
    private final AssetMapper assetMapper;

    public FinancialProductService(FinancialProductMapper productMapper, AssetMapper assetMapper) {
        this.productMapper = productMapper;
        this.assetMapper = assetMapper;
    }

    public List<FinancialProduct> findAll() {
        return productMapper.findAll();
    }

    public FinancialProduct findById(Integer id) {
        return productMapper.findById(id);
    }

    @Transactional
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

    @Transactional
    public int insert(FinancialProduct product) {
        return productMapper.insert(product);
    }

    public int updateStatus(Integer productId, String status) {
        return productMapper.updateStatus(productId, status);
    }
}
