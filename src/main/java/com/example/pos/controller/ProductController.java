package com.example.pos.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pos.entity.Product;
import com.example.pos.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Page<Product> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return productService.page(keyword, pageNum, pageSize);
    }

    @GetMapping("/list")
    public List<Product> list() {
        return productService.list();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PostMapping
    public boolean save(@RequestBody Product product) {
        return productService.save(product);
    }

    @PutMapping
    public boolean update(@RequestBody Product product) {
        return productService.updateById(product);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return productService.removeById(id);
    }
}
