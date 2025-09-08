package com.soft.service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.controller.OrdersController;
import com.soft.entity.Goods;
import com.soft.entity.Orders;
import com.soft.mapper.GoodsMapper;
import com.soft.mapper.OrdersMapper;

@Service
public class OrdersService {
	@Autowired
	private OrdersMapper ordersMapper;
	@Autowired
	private GoodsMapper goodsMapper;
	// 查询订单状态数
	public Map<String, Long> getOrdersStats() {
	    Map<String, Long> stats = new HashMap<>();
	    
	    // 总数
	    long total = ordersMapper.selectCount(null);
	    stats.put("total", total);
	    
	    // 已完成订单数量
	    QueryWrapper<Orders> RefundedWrapper = new QueryWrapper<>();
	    RefundedWrapper.in("orders_status", Arrays.asList("Refunded", "已退款"));
	    long Refunded = ordersMapper.selectCount(RefundedWrapper);
	    stats.put("Refunded", Refunded);
	    QueryWrapper<Orders> deliveredWrapper = new QueryWrapper<>();
	    deliveredWrapper.in("orders_status", Arrays.asList("delivered", "已收货"));
	    long delivered = ordersMapper.selectCount(deliveredWrapper);
	    stats.put("delivered", delivered);
	    long done=delivered+Refunded;
	    stats.put("done", done);
	    // 运输中订单数量
	    QueryWrapper<Orders> pendingWrapper = new QueryWrapper<>();
	    pendingWrapper.in("orders_status", Arrays.asList("pending", "已发货 运输中"));
	    long pending = ordersMapper.selectCount(pendingWrapper);
	    stats.put("pending", pending);

	    // 待处理订单数量
	    QueryWrapper<Orders> todo1Wrapper = new QueryWrapper<>();
	    QueryWrapper<Orders> todo2Wrapper = new QueryWrapper<>();
	    todo1Wrapper.in("orders_status", Arrays.asList("todopeng", "待发货"));
	    long todo1=ordersMapper.selectCount(todo1Wrapper);
	    stats.put("todopeng", todo1);
	    todo2Wrapper.in("orders_status", Arrays.asList("todorefund", "申请退款"));
	    long todo2=ordersMapper.selectCount(todo2Wrapper);
	    stats.put("todorefund", todo2);
	    long todo = todo1+todo2;
	    stats.put("todo", todo);
	    return stats;
	}
	//分页查询所有订单
	public Page<Orders> queryOrderslistPage(int current,int size){
		Page<Orders> page =new Page<>(current,size);
		return ordersMapper.selectPage(page, null);
	}
	//根据订单Id修改订单
	public int updateStatusById(Orders orders) {
		return ordersMapper.updateById(orders);
	}
	//查询一个
	public Orders queryOne(String ordersId) {
		return ordersMapper.selectById(ordersId);
	}
	// 统计所有订单中各类型商品的数量
	public Map<String, Long> getGoodsTypeCountInOrders() {
	    Map<String, Long> typeCount = new HashMap<>();
	    // 初始化四种类型的计数为0
	    typeCount.put("live", 0L);
	    typeCount.put("sport", 0L);
	    typeCount.put("play", 0L);
	    typeCount.put("out", 0L);
	    
	    // 查询所有订单
	    List<Orders> allOrders = ordersMapper.selectList(null);
	    
	    for (Orders order : allOrders) {
	        // 获取订单中的商品ID
	        int goodsId = order.getGoodsId();
	        // 根据商品ID查询商品信息
	        Goods goods = goodsMapper.selectById(goodsId);
	        if (goods == null) {
	            continue; // 商品不存在则跳过
	        }
	        
	        // 获取商品类型并累加计数
	        String goodsType = goods.getGoodsType();
	        if (goodsType != null) {
	            switch (goodsType) {
	                case "live":
	                case "生活服务":
	                    typeCount.put("live", typeCount.get("live") + 1);
	                    break;
	                case "sport":
	                case "运动健康":
	                    typeCount.put("sport", typeCount.get("sport") + 1);
	                    break;
	                case "play":
	                case "影视娱乐":
	                    typeCount.put("play", typeCount.get("play") + 1);
	                    break;
	                case "out":
	                case "出行便利":
	                    typeCount.put("out", typeCount.get("out") + 1);
	                    break;
	                default:
	                    // 可以添加默认类型的处理或忽略
	                    break;
	            }
	        }
	    }
	    
	    return typeCount;
	}

}
