package com.soft.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.Orders;
import com.soft.service.OrdersService;

@CrossOrigin
@RestController
@RequestMapping("/Orders")
public class OrdersController {

    private final PersonalController personalController;
	@Autowired
	private OrdersService ordersService;

    OrdersController(PersonalController personalController) {
        this.personalController = personalController;
    }
	//查询所有订单
	@RequestMapping("/queryAll")
	public Map<String, Long> getOrdersStatus(){
		return ordersService.getOrdersStats();
	}
	//分页查询所有订单
	@RequestMapping("/queryAllListPage")
	public Page<Orders> queryOrderslistPage(int current,int size){
		return ordersService.queryOrderslistPage(current, size);
	}
	//修改订单
	@RequestMapping("/updateOrders")
	public Map<String, String> updateOrder(@RequestBody Orders orders) {
		int num=ordersService.updateStatusById(orders);
		 Map<String, String> rest = new HashMap<>();
			if(num==1) {
				 rest.put("state", "success");
		         rest.put("message", "修改成功");
		         return rest;
			}else {
				rest.put("state", "error");
		         rest.put("message", "修改失败");
		         return rest;
			}
	}
	//查询一个
	@RequestMapping("queryOne")
	public Orders queryOne(String ordersId) {
		return ordersService.queryOne(ordersId);
	}
	@RequestMapping("/queryAllwithType")
	public Map<String, Long> getGoodsTypeCountInOrders() {
		return ordersService.getGoodsTypeCountInOrders();
	}
	@RequestMapping("/getRecent7DaysOrderStats")
    public Map<String, Object> getRecent7DaysOrderStats() {
        return ordersService.getRecent7DaysOrderStats();
    }
}
