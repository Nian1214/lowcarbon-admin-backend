package com.soft.service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.time.temporal.ChronoUnit;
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
		//获取用户排名（总积分）
		public List<List<String>> sortByTotalCarbonEmission() {
		    QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
		    queryWrapper.orderByDesc("total_carbon_emission");
		    queryWrapper.last("LIMIT 400");
		    List<CarbonAccount> carbonAccounts = CarbonAccountMapper.selectList(queryWrapper);
		    
		    List<List<String>> resultList = new ArrayList<>();
		    int i=1;
		    for (CarbonAccount account : carbonAccounts) {
		        // 根据userId查询对应的用户信息
		        UserInfo userInfo = UserInfoMapper.selectById(account.getUserId());
		        if (userInfo == null) {
		            continue; // 若用户信息不存在则跳过
		        }
		        // 创建当前用户的信息列表
		        List<String> userData = new ArrayList<>();
		        // 添加用户信息
		        userData.add(i+"");
		        i++;
		        userData.add(userInfo.getUserName());
		        // 添加碳账户信息（BigDecimal转String避免科学计数法）
		        userData.add(userInfo.getUserAddress());
		        userData.add(account.getTotalCarbonEmission().toPlainString());
		        userData.add(account.getCarbonReduction().toPlainString());
		        resultList.add(userData);
		    }
		    return resultList;
		}
		//获取用户排名（现积分）
		public List<List<String>> sortByCarbonEmission() {
		    QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
		    queryWrapper.orderByDesc("carbon_reduction");
		    queryWrapper.last("LIMIT 400");
		    List<CarbonAccount> carbonAccounts = CarbonAccountMapper.selectList(queryWrapper);
		    
		    List<List<String>> resultList = new ArrayList<>();
		    int i=1;
		    for (CarbonAccount account : carbonAccounts) {
		        // 根据userId查询对应的用户信息
		        UserInfo userInfo = UserInfoMapper.selectById(account.getUserId());
		        if (userInfo == null) {
		            continue; // 若用户信息不存在则跳过
		        }
		        // 创建当前用户的信息列表
		        List<String> userData = new ArrayList<>();
		        // 添加用户信息
		        userData.add(i+"");
		        i++;
		        userData.add(userInfo.getUserName());
		        // 添加碳账户信息（BigDecimal转String避免科学计数法）
		        userData.add(userInfo.getUserAddress());
		        userData.add(account.getTotalCarbonEmission().toPlainString());
		        userData.add(account.getCarbonReduction().toPlainString());
		        resultList.add(userData);
		    }
		    return resultList;
		}
		//获取居家行为数
		public int[] homeCount() {
			int[] a= {0,0,0};
			QueryWrapper<HomeRecord>hr=new QueryWrapper<>();
			hr.eq("home_action_name", "节水");
			a[0]=homeRecordMapper.selectCount(hr).intValue();
			QueryWrapper<HomeRecord>hr1=new QueryWrapper<>();
			hr1.eq("home_action_name", "节电");
			a[1]=homeRecordMapper.selectCount(hr1).intValue();
			QueryWrapper<HomeRecord>hr2=new QueryWrapper<>();
			hr2.eq("home_action_name", "衣物回收");
			a[2]=homeRecordMapper.selectCount(hr2).intValue();
			return a;
		}
		//获取出行行为数
		public int[] travelCount() {
			int[] a= {0,0,0,0,0};
			QueryWrapper<TravelRecord>tr=new QueryWrapper<>();
			tr.eq("travel_mode", "步行");
			a[0]=travelRecordMapper.selectCount(tr).intValue();
			QueryWrapper<TravelRecord>tr1=new QueryWrapper<>();
			tr1.eq("travel_mode", "地铁");
			a[1]=travelRecordMapper.selectCount(tr1).intValue();
			QueryWrapper<TravelRecord>tr2=new QueryWrapper<>();
			tr2.eq("travel_mode", "自行车");
			a[2]=travelRecordMapper.selectCount(tr2).intValue();
			QueryWrapper<TravelRecord>tr3=new QueryWrapper<>();
			tr3.eq("travel_mode", "公交");
			a[3]=travelRecordMapper.selectCount(tr3).intValue();
			QueryWrapper<TravelRecord>tr4=new QueryWrapper<>();
			tr4.eq("travel_mode", "拼车");
			a[4]=travelRecordMapper.selectCount(tr4).intValue();
			return a;
		}
		//获取最近一周用户每日增长量
		public int[] userCount12334567() {
		    int[] counts = new int[7];
		    // 定义日期时间格式化器
		    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		    DateTimeFormatter fullFormatter = DateTimeFormatter.ofPattern("yyyyMMdd HH:mm:ss");
		    
		    // 获取当前时间，作为基准时间
		    LocalDateTime now = LocalDateTime.now();
		    
		    for (int i = 0; i < 7; i++) {
		        try {
		            // 计算目标日期（从今天往前推i天）
		            LocalDateTime targetDate = now.minus(i, ChronoUnit.DAYS);
		            // 格式化日期部分
		            String dateStr = dateFormatter.format(targetDate);
		            
		            // 构建当天的开始和结束时间
		            String startTimeStr = dateStr + " 00:00:00";
		            String endTimeStr = dateStr + " 23:59:59";
		            
		            // 解析为LocalDateTime
		            LocalDateTime startDate = LocalDateTime.parse(startTimeStr, fullFormatter);
		            LocalDateTime endDate = LocalDateTime.parse(endTimeStr, fullFormatter);
		            
		            // 构建查询条件
		            QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
		            // 注意：如果数据库字段是datetime类型，MyBatis-Plus可以直接支持LocalDateTime
		            queryWrapper.between("last_update_time", startDate, endDate);
		            
		            // 执行查询并计数
		            counts[i] = CarbonAccountMapper.selectCount(queryWrapper).intValue();
		        } catch (Exception e) {
		            e.printStackTrace();
		            counts[i] = 0;
		        }
		    }
		    return counts;
		}
}