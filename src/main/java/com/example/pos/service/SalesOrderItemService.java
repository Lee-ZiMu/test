package com.example.pos.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pos.entity.SalesOrderItem;
import com.example.pos.mapper.SalesOrderItemMapper;
import org.springframework.stereotype.Service;

@Service
public class SalesOrderItemService extends ServiceImpl<SalesOrderItemMapper, SalesOrderItem> {
}
