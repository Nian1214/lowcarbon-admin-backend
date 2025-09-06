package com.soft.controller;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.Goods;
import com.soft.mapper.GoodsMapper;
import com.soft.service.GoodsService;
@CrossOrigin
@RestController
@RequestMapping("/Goods")
public class GoodsController {
	@Autowired 
	private GoodsService goodsService;
	//查询所有商品
	@RequestMapping("/queryAll")
	public Map<String, Long> getGoodsStats() {
		return goodsService.getGoodsStats();
	}
	//分页查询商品
	@RequestMapping("/queryAllListPage")
	public Page<Goods> queryGoodsListPage(int current,int size){
		return goodsService.queryGoodslistPage(current, size);
	}
	//添加商品
	@RequestMapping("/addGoods")
	public Map<String, String> addGoods(@RequestBody Goods goods){
		int num=goodsService.addGoods(goods);
		Map<String, String> rest = new HashMap<>();
		if(num==1) {
			 rest.put("state", "success");
	         rest.put("message", "增加成功");
	         return rest;
		}else {
			rest.put("state", "error");
	         rest.put("message", "增加失败");
	         return rest;
		}
	}
	//删除商品
	@RequestMapping("/delGoods")
	public Map<String, String> delGoodsById(int goodsId){
		return goodsService.delGoodsById(goodsId);
	}
	//删除选中商品
	@RequestMapping("/delSelect")
	public Map<String, String>delSelect(@RequestBody List<Map<String, Object>> select){
		int num=goodsService.delSelect(select);
		Map<String, String> rest = new HashMap<>();
		if(num==select.size()) {
			 rest.put("state", "success");
	         rest.put("message", "成功删除"+num+"件商品");
	         return rest;
		}else {
			rest.put("state", "error");
	         rest.put("message", "删除出现错误，有"+(select.size()-num)+"件商品未被删除");
	         return rest;
		}
	}
}
