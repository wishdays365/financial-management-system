package com.financial.service;

import com.financial.entity.Asset;
import com.financial.mapper.AssetMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetService {
    private final AssetMapper assetMapper;

    public AssetService(AssetMapper assetMapper) {
        this.assetMapper = assetMapper;
    }

    public List<Asset> findByCustomerId(Integer customerId) {
        return assetMapper.findByCustomerId(customerId);
    }

    public Asset findById(Integer id) {
        return assetMapper.findById(id);
    }

    public int updateStatus(Integer assetId, String status) {
        return assetMapper.updateStatus(assetId, status);
    }
}
