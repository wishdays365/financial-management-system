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
public class FundService {
    private final FundMapper fundMapper;
    private final AssetMapper assetMapper;

    public FundService(FundMapper fundMapper, AssetMapper assetMapper) {
        this.fundMapper = fundMapper;
        this.assetMapper = assetMapper;
    }

    public List<Fund> findAll() {
        return fundMapper.findAll();
    }

    public Fund findById(Integer id) {
        return fundMapper.findById(id);
    }

    @Transactional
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

    @Transactional
    public int insert(Fund fund) {
        return fundMapper.insert(fund);
    }

    public int updateStatus(Integer fundId, String status) {
        return fundMapper.updateStatus(fundId, status);
    }
}
