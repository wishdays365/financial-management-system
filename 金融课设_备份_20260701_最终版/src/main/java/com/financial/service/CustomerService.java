package com.financial.service;

import com.financial.entity.Customer;
import com.financial.mapper.CustomerMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    public Customer findById(Integer id) {
        return customerMapper.findById(id);
    }

    public Customer findByPhone(String phone) {
        return customerMapper.findByPhone(phone);
    }

    public List<Customer> findAll() {
        return customerMapper.findAll();
    }

    public int register(Customer customer) {
        return customerMapper.insert(customer);
    }

    public int update(Customer customer) {
        return customerMapper.update(customer);
    }

    public int deleteById(Integer id) {
        return customerMapper.deleteById(id);
    }

    public Customer login(String phone, String password) {
        Customer customer = customerMapper.findByPhone(phone);
        if (customer != null && customer.getLoginPassword().equals(password)) {
            return customer;
        }
        return null;
    }
}
