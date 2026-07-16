package com.financial.service;

import com.financial.entity.Asset;
import com.financial.entity.Insurance;
import com.financial.mapper.AssetMapper;
import com.financial.mapper.InsuranceMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class InsuranceService {
    private final InsuranceMapper insuranceMapper;
    private final AssetMapper assetMapper;

    public InsuranceService(InsuranceMapper insuranceMapper, AssetMapper assetMapper) {
        this.insuranceMapper = insuranceMapper;
        this.assetMapper = assetMapper;
    }

    public List<Insurance> findAll() {
        return insuranceMapper.findAll();
    }

    public Insurance findById(Integer id) {
        return insuranceMapper.findById(id);
    }

    @Transactional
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

    @Transactional
    public int insert(Insurance insurance) {
        return insuranceMapper.insert(insurance);
    }

    public int updateStatus(Integer insuranceId, String status) {
        return insuranceMapper.updateStatus(insuranceId, status);
    }
}
