package com.example.pos.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pos.entity.Customer;
import com.example.pos.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public Page<Customer> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return customerService.page(keyword, pageNum, pageSize);
    }

    @GetMapping("/list")
    public List<Customer> list() {
        return customerService.list();
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.getById(id);
    }

    @PostMapping
    public boolean save(@RequestBody Customer customer) {
        return customerService.save(customer);
    }

    @PutMapping
    public boolean update(@RequestBody Customer customer) {
        return customerService.updateById(customer);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) {
        return customerService.removeById(id);
    }
}
