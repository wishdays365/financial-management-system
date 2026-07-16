package com.financial.mapper;

import com.financial.entity.FinancialProduct;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FinancialProductMapper {
    List<FinancialProduct> findAll();
    FinancialProduct findById(Integer id);
    int insert(FinancialProduct product);
    int updateStatus(@Param("productId") Integer productId, @Param("status") String status);
}
