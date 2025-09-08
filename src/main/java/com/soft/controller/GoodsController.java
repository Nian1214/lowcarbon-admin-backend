package com.soft.controller;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
	// 带条件的分页查询
		@RequestMapping("/queryByCondition")
		public Page<Goods> queryByCondition(
				@RequestParam int current, 
				@RequestParam int size,
				@RequestParam(required = false) String goodsName,
				@RequestParam(required = false) String goodsType,
				@RequestParam(required = false) String goodsStatus) {
			return goodsService.queryGoodsByCondition(current, size, goodsName, goodsType, goodsStatus);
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
	//根据商品Id修改商品详情
	@RequestMapping("/updateGoods")
	public Map<String, String> updateGoods(@RequestBody Goods goods){
		int num=goodsService.updateGoodsById(goods);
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
	@RequestMapping("/queryOne")
	public Goods queryOne(String goodsId) {
		return goodsService.queryOne(goodsId);
	}
	//根据状态
	@RequestMapping("/queryByStatus")
	public List<Map<String, String>> queryGoodsByStatus(String goodsStatus) {
		return goodsService.queryGoodsByStatus(goodsStatus);
	}
	//根据类型
	@RequestMapping("/queryByType")
	public List<Map<String, String>> queryGoodsByType(String goodsType) {
		return goodsService.queryGoodsByType(goodsType);
	}
}

