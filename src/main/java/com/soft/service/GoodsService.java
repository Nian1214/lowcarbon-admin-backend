package com.soft.service;

import java.util.ArrayList;
import java.util.Arrays;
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
	// 查询上下架数
	public Map<String, Long> getGoodsStats() {
	    Map<String, Long> stats = new HashMap<>();
	    
	    // 总数
	    long total = goodsMapper.selectCount(null);
	    stats.put("total", total);
	    
	    // 上架商品数量
	    QueryWrapper<Goods> publishedWrapper = new QueryWrapper<>();
	    publishedWrapper.in("goods_status", Arrays.asList("published", "已上架"));
	    long published = goodsMapper.selectCount(publishedWrapper);
	    stats.put("published", published);
	    
	    // 以下架商品数量
	    QueryWrapper<Goods> unpublishedWrapper = new QueryWrapper<>();
	    unpublishedWrapper.in("goods_status", Arrays.asList("unpublished", "已下架"));
	    long unpublished = goodsMapper.selectCount(unpublishedWrapper);
	    stats.put("unpublished", unpublished);

	    // 以下架商品数量
	    QueryWrapper<Goods> topublishedWrapper = new QueryWrapper<>();
	    topublishedWrapper.in("goods_status", Arrays.asList("topublished", "待上架"));
	    long topublished = goodsMapper.selectCount(topublishedWrapper);
	    stats.put("topublished", topublished);
	    return stats;
	}
	// 分页查询所有商品所有信息
		public Page<Goods> queryGoodslistPage(int current, int size) {
			Page<Goods> page = new Page<>(current, size);
			return goodsMapper.selectPage(page, null);
		}
		
		// 带条件的分页查询
		public Page<Goods> queryGoodsByCondition(int current, int size, String goodsName, String goodsType, String goodsStatus) {
			Page<Goods> page = new Page<>(current, size);
			QueryWrapper<Goods> queryWrapper = new QueryWrapper<>();
			
			// 动态添加查询条件
			if (goodsName != null && !goodsName.isEmpty()) {
				queryWrapper.like("goods_name", goodsName); // 模糊查询商品名称
			}
			if (goodsType != null && !goodsType.isEmpty()) {
				queryWrapper.eq("goods_type", goodsType); // 精确匹配商品类型
			}
			if (goodsStatus != null && !goodsStatus.isEmpty()) {
				queryWrapper.eq("goods_status", goodsStatus); // 精确匹配商品状态
			}
			
			// 可以根据需要添加排序
			queryWrapper.orderByDesc("create_time"); // 假设表中有创建时间字段，按创建时间降序
			
			return goodsMapper.selectPage(page, queryWrapper);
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
	//根据商品Id修改商品详情
	public int updateGoodsById(Goods goods) {
		return goodsMapper.updateById(goods);
	}
	//查询一个
	public Goods queryOne(String goodsId) {
		return goodsMapper.selectById(goodsId);
	}
	// 根据上架状态查询所有商品
	public List<Map<String, String>> queryGoodsByStatus(String goodsStatus) {
	    QueryWrapper<Goods> qw = new QueryWrapper<>();
	    qw.eq("goods_status", goodsStatus);
	    List<Goods> goodsList = goodsMapper.selectList(qw);
	    List<Map<String, String>> resultList = new ArrayList<>();

	    for (Goods goods : goodsList) {
	        Map<String, String> map = new HashMap<>();
	        map.put("goodsId", goods.getGoodsId() + "");
	        map.put("goodsName", goods.getGoodsName());
	        map.put("goodsDetails", goods.getGoodsDetails());
	        map.put("carbonPrice", goods.getCarbonPrice() + "");
	        map.put("moneyPrice", goods.getMoneyPrice() + "");
	        map.put("goodsType", goods.getGoodsType());
	        map.put("goodsImage", goods.getGoodsImage());
	        map.put("goodsStatus", goods.getGoodsStatus());
	        map.put("goodsStock", goods.getGoodsStock());
	        resultList.add(map);
	    }

	    return resultList;
	}
	// 根据商品类型查询所有商品
	public List<Map<String, String>> queryGoodsByType(String goodsType) {
	    QueryWrapper<Goods> qw = new QueryWrapper<>();
	    qw.eq("goods_type", goodsType);
	    List<Goods> goodsList = goodsMapper.selectList(qw);
	    List<Map<String, String>> resultList = new ArrayList<>();

	    for (Goods goods : goodsList) {
	        Map<String, String> map = new HashMap<>();
	        map.put("goodsId", String.valueOf(goods.getGoodsId()));
	        map.put("goodsName", goods.getGoodsName());
	        map.put("goodsDetails", goods.getGoodsDetails());
	        map.put("carbonPrice", String.valueOf(goods.getCarbonPrice()));
	        map.put("moneyPrice", String.valueOf(goods.getMoneyPrice()));
	        map.put("goodsType", goods.getGoodsType());
	        map.put("goodsImage", goods.getGoodsImage());
	        map.put("goodsStatus", goods.getGoodsStatus());
	        map.put("goodsStock", goods.getGoodsStock());
	        resultList.add(map);
	    }

	    return resultList;
	}
    
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
