package com.financial.mapper;

import com.financial.entity.Fund;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FundMapper {
    List<Fund> findAll();
    Fund findById(Integer id);
    int insert(Fund fund);
    int updateStatus(@Param("fundId") Integer fundId, @Param("status") String status);
}
