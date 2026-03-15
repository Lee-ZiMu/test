package com.example.pos.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.pos.entity.PurchaseOrder;
import com.example.pos.entity.PurchaseOrderItem;
import com.example.pos.service.PurchaseOrderService;
import com.example.pos.service.PurchaseOrderItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase")
public class PurchaseOrderController {

    private final PurchaseOrderService orderService;
    private final PurchaseOrderItemService itemService;

    public PurchaseOrderController(PurchaseOrderService orderService, 
                                    PurchaseOrderItemService itemService) {
        this.orderService = orderService;
        this.itemService = itemService;
    }

    @GetMapping
    public Page<PurchaseOrder> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return orderService.page(keyword, pageNum, pageSize);
    }

    @GetMapping("/{id}")
    public PurchaseOrder getById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @GetMapping("/{id}/items")
    public List<PurchaseOrderItem> getItems(@PathVariable Long id) {
        return itemService.list(new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<PurchaseOrderItem>()
                .eq(PurchaseOrderItem::getOrderId, id));
    }

    @PostMapping
    public Long create(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request.getOrder(), request.getItems());
    }

    @PutMapping("/{id}/receive")
    public boolean receive(@PathVariable Long id) {
        orderService.receive(id);
        return true;
    }
}

class CreateOrderRequest {
    private PurchaseOrder order;
    private List<PurchaseOrderItem> items;

    public PurchaseOrder getOrder() { return order; }
    public void setOrder(PurchaseOrder order) { this.order = order; }
    public List<PurchaseOrderItem> getItems() { return items; }
    public void setItems(List<PurchaseOrderItem> items) { this.items = items; }
}
