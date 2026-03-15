package com.example.pos.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.PurchaseOrder;
import com.example.pos.entity.PurchaseOrderItem;
import com.example.pos.entity.Stock;
import com.example.pos.mapper.PurchaseOrderMapper;
import com.example.pos.mapper.PurchaseOrderItemMapper;
import com.example.pos.mapper.StockMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseOrderService extends ServiceImpl<PurchaseOrderMapper, PurchaseOrder> {

    private final PurchaseOrderItemService itemService;
    private final StockMapper stockMapper;
    private final ProductService productService;

    public PurchaseOrderService(PurchaseOrderItemService itemService, 
                                 StockMapper stockMapper, 
                                 ProductService productService) {
        this.itemService = itemService;
        this.stockMapper = stockMapper;
        this.productService = productService;
    }

    public Page<PurchaseOrder> page(String keyword, Integer pageNum, Integer pageSize) {
        Page<PurchaseOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PurchaseOrder> wrapper = new LambdaQueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like(PurchaseOrder::getOrderNo, keyword);
        }
        wrapper.orderByDesc(PurchaseOrder::getCreateTime);
        return page(page, wrapper);
    }

    @Transactional
    public Long createOrder(PurchaseOrder order, List<PurchaseOrderItem> items) {
        order.setOrderNo("PO" + System.currentTimeMillis());
        order.setStatus("PENDING");
        save(order);
        
        BigDecimal total = BigDecimal.ZERO;
        for (PurchaseOrderItem item : items) {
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
    public void receive(Long orderId) {
        PurchaseOrder order = getById(orderId);
        if (order != null && "PENDING".equals(order.getStatus())) {
            order.setStatus("RECEIVED");
            order.setOrderDate(LocalDateTime.now());
            updateById(order);
            
            // 更新库存
            List<PurchaseOrderItem> items = itemService.list(
                new LambdaQueryWrapper<PurchaseOrderItem>().eq(PurchaseOrderItem::getOrderId, orderId)
            );
            for (PurchaseOrderItem item : items) {
                productService.updateStock(item.getProductId(), item.getQuantity());
            }
        }
    }
}
