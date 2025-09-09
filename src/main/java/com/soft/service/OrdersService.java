package com.soft.service;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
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
	
	// 获取近7天每日订单数量统计
	public Map<String, Object> getRecent7DaysOrderStats() {
	    Map<String, Object> result = new HashMap<>();
	    List<String> dateList = new ArrayList<>();
	    List<Integer> orderCountList = new ArrayList<>();
	    
	    // 关键修正：使用LocalDate（仅日期）处理，避免时间部分干扰
	    LocalDate today = LocalDate.now();
	    LocalDate sevenDaysAgo = today.minusDays(6); // 包含今天共7天（今天-6天前）
	    
	    // 按日期分组查询（注意数据库字段是orders_ctime，类型为date）
	    QueryWrapper<Orders> queryWrapper = new QueryWrapper<>();
	    // 范围条件修正：用LocalDate的起始和结束日期（不含时间）
	    queryWrapper.ge("orders_ctime", sevenDaysAgo)  // 大于等于7天前的日期
	               .le("orders_ctime", today)          // 小于等于今天（不含时间）
	               .select("orders_ctime as date, COUNT(*) as count")  // 直接用date字段，无需格式化
	               .groupBy("orders_ctime")
	               .orderByAsc("orders_ctime");
	    
	    // 执行查询
	    List<Map<String, Object>> orderStats = ordersMapper.selectMaps(queryWrapper);
	    
	    // 处理查询结果（日期直接转换为字符串）
	    for (Map<String, Object> stat : orderStats) {
	        // 数据库date类型查询后是java.sql.Date，直接格式化
	        Date date = (Date) stat.get("date");
	        dateList.add(date.toLocalDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
	        orderCountList.add(((Number) stat.get("count")).intValue());
	    }
	    
	    // 补全缺失的日期（确保7天完整数据）
	    fillMissingDates(dateList, orderCountList, sevenDaysAgo, today);
	    
	    result.put("dateList", dateList);
	    result.put("orderCountList", orderCountList);
	    return result;
	}

	// 补全缺失的日期（参数改为LocalDate，更贴合实际类型）
	private void fillMissingDates(List<String> dateList, List<Integer> countList, 
	                             LocalDate start, LocalDate end) {
	    List<String> allDates = new ArrayList<>();
	    LocalDate current = start;
	    
	    // 生成7天完整日期列表（仅日期）
	    while (!current.isAfter(end)) {
	        allDates.add(current.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
	        current = current.plusDays(1);
	    }
	    
	    // 补全缺失的日期，订单数填0
	    List<String> newDateList = new ArrayList<>();
	    List<Integer> newCountList = new ArrayList<>();
	    
	    for (String date : allDates) {
	        newDateList.add(date);
	        int index = dateList.indexOf(date);
	        newCountList.add(index != -1 ? countList.get(index) : 0);
	    }
	    
	    dateList.clear();
	    countList.clear();
	    dateList.addAll(newDateList);
	    countList.addAll(newCountList);
	}

}
