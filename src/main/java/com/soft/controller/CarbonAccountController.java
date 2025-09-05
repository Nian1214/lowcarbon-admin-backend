package com.soft.controller;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soft.service.CarbonAccountService;

@RestController
@RequestMapping("/CarbonAccountController")
public class CarbonAccountController {
	@Autowired
	private CarbonAccountService carbonAccountService;

	@RequestMapping("/userCoun")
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
}