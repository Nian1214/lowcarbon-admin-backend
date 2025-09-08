package com.soft.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.soft.entity.Orders;

@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

}
