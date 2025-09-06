package com.soft.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.Goods;
import com.soft.mapper.GoodsMapper;

@Service
public class GoodsService {
	@Autowired
	private GoodsMapper goodsMapper;
	//查询所有商品信息
	public List<Goods> queryAll(){
		QueryWrapper<Goods> all =new QueryWrapper<>();
		return goodsMapper.selectList(all);
	}
	//分页查询所有商品所有信息
	public Page<Goods> queryGoodslistPage(int current,int size){
		Page<Goods> page = new Page<>(current,size);
		return goodsMapper.selectPage(page, null);
	}
	//添加商品
	public int addGoods(Goods goods) {
		return goodsMapper.insert(goods);
	}
	//删除商品
	public Map<String, String> delGoodsById(int goodsId){
		Map<String, String> rest = new HashMap<>();
		int  num=goodsMapper.deleteById(goodsId);
		if (num == 1) {
            rest.put("state", "success");
            rest.put("message", "删除成功");
        } else {
            rest.put("state", "error");
            rest.put("message", "删除失败");
        }
		return rest;
	}
	//删除选中商品
	public int delSelect(List<Map<String, Object>> select) {
		int count=0;
		if(select!=null) {
			for(int i=0;i<select.size();i++) {
				String id =select.get(i).get("goodsId").toString();
				int num=goodsMapper.deleteById(id);
				count+=num;
			}
		}
		return count;
	}
}
