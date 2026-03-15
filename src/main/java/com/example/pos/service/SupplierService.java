package com.example.pos.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.Supplier;
import com.example.pos.mapper.SupplierMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SupplierService extends ServiceImpl<SupplierMapper, Supplier> {

    public Page<Supplier> page(String keyword, Integer pageNum, Integer pageSize) {
        Page<Supplier> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Supplier> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Supplier::getName, keyword)
                   .or().like(Supplier::getCode, keyword);
        }
        return page(page, wrapper);
    }
}
