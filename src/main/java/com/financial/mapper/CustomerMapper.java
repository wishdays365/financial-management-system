package com.financial.mapper;

import com.financial.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CustomerMapper {
    Customer findById(Integer id);
    Customer findByPhone(String phone);
    List<Customer> findAll();
    int insert(Customer customer);
    int update(Customer customer);
    int deleteById(Integer id);
}
