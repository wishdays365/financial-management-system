package com.financial.mapper;

import com.financial.entity.Asset;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AssetMapper {
    List<Asset> findByCustomerId(Integer customerId);
    Asset findById(Integer id);
    int insert(Asset asset);
    int updateStatus(@Param("assetId") Integer assetId, @Param("status") String status);
    int deleteByCustomerId(@Param("customerId") Integer customerId);
}
