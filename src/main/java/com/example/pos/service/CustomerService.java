package com.example.pos.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.Customer;
import com.example.pos.mapper.CustomerMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class CustomerService extends ServiceImpl<CustomerMapper, Customer> {

    public Page<Customer> page(String keyword, Integer pageNum, Integer pageSize) {
        Page<Customer> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Customer> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Customer::getName, keyword)
                   .or().like(Customer::getCode, keyword);
        }
        return page(page, wrapper);
    }
}
