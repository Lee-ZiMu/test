package com.example.pos.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.SalesOrder;
import com.example.pos.entity.SalesOrderItem;
import com.example.pos.mapper.SalesOrderMapper;
import com.example.pos.mapper.SalesOrderItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalesOrderService extends ServiceImpl<SalesOrderMapper, SalesOrder> {

    private final SalesOrderItemService itemService;
    private final ProductService productService;

    public SalesOrderService(SalesOrderItemService itemService, ProductService productService) {
        this.itemService = itemService;
        this.productService = productService;
    }

    public Page<SalesOrder> page(String keyword, Integer pageNum, Integer pageSize) {
        Page<SalesOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SalesOrder> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(SalesOrder::getOrderNo, keyword);
        }
        wrapper.orderByDesc(SalesOrder::getCreateTime);
        return page(page, wrapper);
    }

    @Transactional
    public Long createOrder(SalesOrder order, List<SalesOrderItem> items) {
        order.setOrderNo("SO" + System.currentTimeMillis());
        order.setStatus("PENDING");
        save(order);
        
        BigDecimal total = BigDecimal.ZERO;
        for (SalesOrderItem item : items) {
            item.setOrderId(order.getId());
            item.setAmount(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
            total = total.add(item.getAmount());
            itemService.save(item);
        }
        
        order.setTotalAmount(total);
        updateById(order);
        return order.getId();
    }

    @Transactional
    public void ship(Long orderId) {
        SalesOrder order = getById(orderId);
        if (order != null && "PENDING".equals(order.getStatus())) {
            order.setStatus("SHIPPED");
            order.setOrderDate(LocalDateTime.now());
            updateById(order);
            
            // 扣减库存
            List<SalesOrderItem> items = itemService.list(
                new LambdaQueryWrapper<SalesOrderItem>().eq(SalesOrderItem::getOrderId, orderId)
            );
            for (SalesOrderItem item : items) {
                productService.updateStock(item.getProductId(), -item.getQuantity());
            }
        }
    }
}
