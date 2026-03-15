package com.example.pos.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pos.entity.Supplier;
import com.example.pos.service.SupplierService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public Page<Supplier> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return supplierService.page(keyword, pageNum, pageSize);
    }

    @GetMapping("/list")
    public List<Supplier> list() {
        return supplierService.list();
    }

    @GetMapping("/{id}")
    public Supplier getById(@PathVariable Long id) {
        return supplierService.getById(id);
    }

    @PostMapping
    public boolean save(@RequestBody Supplier supplier) {
        return supplierService.save(supplier);
    }

    @PutMapping
    public boolean update(@RequestBody Supplier supplier) {
        return supplierService.updateById(supplier);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return supplierService.removeById(id);
    }
}
