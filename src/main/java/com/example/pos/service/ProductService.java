package com.example.pos.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.Product;
import com.example.pos.mapper.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class ProductService extends ServiceImpl<ProductMapper, Product> {

    public Page<Product> page(String keyword, Integer pageNum, Integer pageSize) {
        Page<Product> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Product::getName, keyword)
                   .or().like(Product::getCode, keyword);
        }
        return page(page, wrapper);
    }

    public boolean updateStock(Long productId, Integer quantity) {
        Product product = getById(productId);
        if (product != null) {
            product.setStockQuantity(product.getStockQuantity() + quantity);
            return updateById(product);
        }
        return false;
    }
}
