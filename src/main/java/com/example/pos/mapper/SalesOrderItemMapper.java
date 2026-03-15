package com.example.pos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pos.entity.SalesOrderItem;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SalesOrderItemMapper extends BaseMapper<SalesOrderItem> {
}
