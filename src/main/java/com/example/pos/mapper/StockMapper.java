package com.example.pos.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pos.entity.Stock;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StockMapper extends BaseMapper<Stock> {
}
