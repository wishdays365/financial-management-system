package com.financial.mapper;

import com.financial.entity.Insurance;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface InsuranceMapper {
    List<Insurance> findAll();
    Insurance findById(Integer id);
    int insert(Insurance insurance);
    int updateStatus(@Param("insuranceId") Integer insuranceId, @Param("status") String status);
}
