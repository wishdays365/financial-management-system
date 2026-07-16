package com.financial.service;

import com.financial.entity.Customer;
import com.financial.mapper.CustomerMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(CustomerMapper customerMapper, PasswordEncoder passwordEncoder) {
        this.customerMapper = customerMapper;
        this.passwordEncoder = passwordEncoder;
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

    /**
     * 注册新用户，密码使用 BCrypt 加密存储
     */
    @Transactional
    public int register(Customer customer) {
        // 对明文密码进行 BCrypt 加密后再存储
        customer.setLoginPassword(passwordEncoder.encode(customer.getLoginPassword()));
        return customerMapper.insert(customer);
    }

    @Transactional
    public int update(Customer customer) {
        return customerMapper.update(customer);
    }

    @Transactional
    public int deleteById(Integer id) {
        return customerMapper.deleteById(id);
    }

    /**
     * 用户登录，使用 BCrypt 验证密码
     */
    public Customer login(String phone, String password) {
        Customer customer = customerMapper.findByPhone(phone);
        if (customer != null && passwordEncoder.matches(password, customer.getLoginPassword())) {
            return customer;
        }
        return null;
    }
}
