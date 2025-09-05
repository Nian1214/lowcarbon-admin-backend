package com.soft.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.soft.entity.CarbonAccount;
import com.soft.entity.HomeRecord;
import com.soft.entity.TravelRecord;
import com.soft.entity.UserInfo;
import com.soft.mapper.CarbonAccountMapper;
import com.soft.mapper.HomeRecordMapper;
import com.soft.mapper.TravelRecordMapper;
import com.soft.mapper.UserInfoMapper;

@Service
public class CarbonAccountService {
	@Autowired
	private CarbonAccountMapper CarbonAccountMapper;
	@Autowired
	private UserInfoMapper UserInfoMapper;
	@Autowired
	private HomeRecordMapper homeRecordMapper;
	@Autowired
	private TravelRecordMapper travelRecordMapper;

	//获取用户总数
	public Long userCount () {
	    QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
	    Long userCount=CarbonAccountMapper.selectCount(queryWrapper);
	    return userCount;
	}
	//获取昨日节碳量
		public int todayCarbonEmission() {
			int re = 0;
			Date today = new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24);
			SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
			String yesterday = simpleDateFormat.format(today);//获取昨天日期
			
			QueryWrapper<HomeRecord>hr=new QueryWrapper<>();
			hr.eq("home_date", yesterday);
			List<HomeRecord> HomeRecordList=homeRecordMapper.selectList(hr);
			for(int i=0;i<HomeRecordList.size();i++) {
				re+=HomeRecordList.get(i).getHomeCarbonReduction().intValue();
			}
			
			QueryWrapper<TravelRecord>tr=new QueryWrapper<>();
			tr.eq("travel_date", yesterday);
			List<TravelRecord> TravelRecordList=travelRecordMapper.selectList(tr);
			for(int i=0;i<TravelRecordList.size();i++) {
				re+=TravelRecordList.get(i).getTravelCarbonReduction().intValue();
			}
			
			return re;
		}
		//获取总节碳量
		public int nowTotalCarbon() {
			int re = 0;
			QueryWrapper<HomeRecord>hr=new QueryWrapper<>();
			List<HomeRecord> HomeRecordList=homeRecordMapper.selectList(hr);
			for(int i=0;i<HomeRecordList.size();i++) {
				re+=HomeRecordList.get(i).getHomeCarbonReduction().intValue();
			}
			
			QueryWrapper<TravelRecord>tr=new QueryWrapper<>();
			List<TravelRecord> TravelRecordList=travelRecordMapper.selectList(tr);
			for(int i=0;i<TravelRecordList.size();i++) {
				re+=TravelRecordList.get(i).getTravelCarbonReduction().intValue();
			}
			
			return re;
		}
		//获取总积分
		public int nowTotalCarbonEmission() {
			int re = 0;
			QueryWrapper<HomeRecord>hr=new QueryWrapper<>();
			List<HomeRecord> HomeRecordList=homeRecordMapper.selectList(hr);
			for(int i=0;i<HomeRecordList.size();i++) {
				re+=HomeRecordList.get(i).getHomeEarnedPoints();
			}
			
			QueryWrapper<TravelRecord>tr=new QueryWrapper<>();
			List<TravelRecord> TravelRecordList=travelRecordMapper.selectList(tr);
			for(int i=0;i<TravelRecordList.size();i++) {
				re+=TravelRecordList.get(i).getTravelEarnedPoints();
			}
			
			return re;
		}
}