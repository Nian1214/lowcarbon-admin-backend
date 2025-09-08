package com.soft.controller;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soft.service.CarbonAccountService;
@CrossOrigin
@RestController
@RequestMapping("/CarbonAccountController")
public class CarbonAccountController {
	@Autowired
	private CarbonAccountService carbonAccountService;

		@RequestMapping("/userCount")
		//返回用户总数
		public long userCount() {
			long a=carbonAccountService.userCount();
			return a;
		}
		//昨日节碳量
		@RequestMapping("/todayCarbonEmission")
		public int todayCarbonEmission() {
			int re=carbonAccountService.todayCarbonEmission();
		    return re;
		}
		
		//总节碳量
		@RequestMapping("/nowTotalCarbon")
		public int nowTotalCarbon() {
			int re=carbonAccountService.nowTotalCarbon();
		    return re;
		}
		//总积分
		@RequestMapping("/nowTotalCarbonEmission")
		public int nowTotalCarbonEmission() {
			int re=carbonAccountService.nowTotalCarbonEmission();
		    return re;
		}
		//总积分排行
		@RequestMapping("/sortByTotalCarbonEmission")
		public List<List<String>> sortByTotalCarbonEmission() {
		    return carbonAccountService.sortByTotalCarbonEmission();
		}
		//净积分排行
		@RequestMapping("/sortByCarbonEmission")
		public List<List<String>> sortByCarbonEmission() {
		    return carbonAccountService.sortByCarbonEmission();
		}
		//获取居家行为数
		@RequestMapping("/homeCount")
		public int[] homeCount() {
			return carbonAccountService.homeCount();
		}
		//获取出行行为数
		@RequestMapping("/travelCount")
		public int[] travelCount() {
			return carbonAccountService.travelCount();
		}
		//获取最近一周用户每日增长量
		@RequestMapping("/userCount12334567")
		public int[] userCount12334567() {
			return carbonAccountService.userCount12334567();
		}
		
}