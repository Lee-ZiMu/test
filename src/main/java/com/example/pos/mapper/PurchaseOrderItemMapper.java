package com.example.pos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pos.entity.PurchaseOrderItem;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PurchaseOrderItemMapper extends BaseMapper<PurchaseOrderItem> {
}
