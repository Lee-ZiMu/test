package com.example.pos.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.PurchaseOrderItem;
import com.example.pos.mapper.PurchaseOrderItemMapper;
import org.springframework.stereotype.Service;

@Service
public class PurchaseOrderItemService extends ServiceImpl<PurchaseOrderItemMapper, PurchaseOrderItem> {
}
