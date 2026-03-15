package com.example.pos.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pos.entity.SalesOrder;
import com.example.pos.entity.SalesOrderItem;
import com.example.pos.service.SalesOrderService;
import com.example.pos.service.SalesOrderItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesOrderController {

    private final SalesOrderService orderService;
    private final SalesOrderItemService itemService;

    public SalesOrderController(SalesOrderService orderService, 
                                 SalesOrderItemService itemService) {
        this.orderService = orderService;
        this.itemService = itemService;
    }

    @GetMapping
    public Page<SalesOrder> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return orderService.page(keyword, pageNum, pageSize);
    }

    @GetMapping("/{id}")
    public SalesOrder getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @GetMapping("/{id}/items")
    public List<SalesOrderItem> getItems(@PathVariable Long id) {
        return itemService.list(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<SalesOrderItem>()
                .eq(SalesOrderItem::getOrderId, id));
    }

    @PostMapping
    public Long create(@RequestBody CreateSalesOrderRequest request) {
        return orderService.createOrder(request.getOrder(), request.getItems());
    }

    @PutMapping("/{id}/ship")
    public boolean ship(@PathVariable Long id) {
        orderService.ship(id);
        return true;
    }
}

class CreateSalesOrderRequest {
    private SalesOrder order;
    private List<SalesOrderItem> items;

    public SalesOrder getOrder() { return order; }
    public void setOrder(SalesOrder order) { this.order = order; }
    public List<SalesOrderItem> getItems() { return items; }
    public void setItems(List<SalesOrderItem> items) { this.items = items; }
}
