package com.soft.service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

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
		    
		    // 翻转数组顺序
		    reverseArray(counts);
		    return counts;
		}

		// 获取过去30天用户每日增长量（已翻转顺序）
		public int[] userCountByLast30Days() {
		    int[] counts = new int[30];
		    // 定义日期时间格式化器
		    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		    DateTimeFormatter fullFormatter = DateTimeFormatter.ofPattern("yyyyMMdd HH:mm:ss");
		    
		    // 获取当前时间，作为基准时间
		    LocalDateTime now = LocalDateTime.now();
		    
		    for (int i = 0; i < 30; i++) {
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
		            queryWrapper.between("last_update_time", startDate, endDate);
		            
		            // 执行查询并计数
		            counts[i] = CarbonAccountMapper.selectCount(queryWrapper).intValue();
		        } catch (Exception e) {
		            e.printStackTrace();
		            counts[i] = 0;
		        }
		    }
		    
		    // 翻转数组顺序
		    reverseArray(counts);
		    return counts;
		}

		// 获取过去12个月用户每月增长量（已翻转顺序）
		public int[] userCountByLast12Months() {
		    int[] counts = new int[12];
		    // 获取当前时间，作为基准时间
		    LocalDateTime now = LocalDateTime.now();
		    
		    for (int i = 0; i < 12; i++) {
		        try {
		            // 计算目标月份（从当前月往前推i个月）
		            LocalDateTime targetMonth = now.minus(i, ChronoUnit.MONTHS);
		            // 获取该月的第一天和最后一天
		            LocalDateTime firstDayOfMonth = targetMonth.with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0).withSecond(0);
		            LocalDateTime lastDayOfMonth = targetMonth.with(TemporalAdjusters.lastDayOfMonth()).withHour(23).withMinute(59).withSecond(59);
		            
		            // 构建查询条件
		            QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
		            queryWrapper.between("last_update_time", firstDayOfMonth, lastDayOfMonth);
		            
		            // 执行查询并计数
		            counts[i] = CarbonAccountMapper.selectCount(queryWrapper).intValue();
		        } catch (Exception e) {
		            e.printStackTrace();
		            counts[i] = 0;
		        }
		    }
		    
		    // 翻转数组顺序
		    reverseArray(counts);
		    return counts;
		}

		// 数组反转工具方法
		private void reverseArray(int[] array) {
		    if (array == null || array.length <= 1) {
		        return;
		    }
		    int left = 0;
		    int right = array.length - 1;
		    while (left < right) {
		        // 交换元素
		        int temp = array[left];
		        array[left] = array[right];
		        array[right] = temp;
		        // 移动指针
		        left++;
		        right--;
		    }
		}


		// 一周内的各种居家行为计数（按天统计，已翻转每行顺序）
		public int[][] homeCount1234567() {
		    String[] actions = {"节水", "节电", "衣物回收"};
		    int[][] result = new int[3][7];
		    LocalDate today = LocalDate.now();
		    for (int i = 0; i < actions.length; i++) {
		        String action = actions[i];
		        for (int day = 0; day < 7; day++) {
		            LocalDate targetDate = today.minusDays(day);
		            QueryWrapper<HomeRecord> query = new QueryWrapper<>();
		            query.eq("home_action_name", action)
		            .apply("DATE(home_date) = {0}", targetDate.toString());
		            result[i][day] = homeRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 一周内的各种出行行为计数（按天统计，已翻转每行顺序）
		public int[][] travelCountByWeek() {
		    String[] travelModes = {"步行", "地铁", "自行车", "公交", "拼车"};
		    int[][] result = new int[travelModes.length][7];
		    LocalDate today = LocalDate.now();
		    for (int i = 0; i < travelModes.length; i++) {
		        String mode = travelModes[i];
		        for (int day = 0; day < 7; day++) {
		            LocalDate targetDate = today.minusDays(day);
		            QueryWrapper<TravelRecord> query = new QueryWrapper<>();
		            query.eq("travel_mode", mode)
		                 .apply("DATE(travel_date) = {0}", targetDate.toString());
		            result[i][day] = travelRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 过去30天内每天的居家行为计数（按天统计，已翻转每行顺序）
		public int[][] homeCountByLast30Days() {
		    String[] actions = {"节水", "节电", "衣物回收"};
		    int[][] result = new int[actions.length][30];
		    LocalDate today = LocalDate.now();
		    
		    for (int i = 0; i < actions.length; i++) {
		        String action = actions[i];
		        for (int day = 0; day < 30; day++) {
		            LocalDate targetDate = today.minusDays(day);
		            QueryWrapper<HomeRecord> query = new QueryWrapper<>();
		            query.eq("home_action_name", action)
		                 .apply("DATE(home_date) = {0}", targetDate.toString());
		            result[i][day] = homeRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 过去12个月内每个月的居家行为计数（按月统计，已翻转每行顺序）
		public int[][] homeCountByLast12Months() {
		    String[] actions = {"节水", "节电", "衣物回收"};
		    int[][] result = new int[actions.length][12];
		    LocalDate today = LocalDate.now();
		    
		    for (int i = 0; i < actions.length; i++) {
		        String action = actions[i];
		        for (int month = 0; month < 12; month++) {
		            LocalDate targetMonth = today.minusMonths(month);
		            int targetYear = targetMonth.getYear();
		            int targetMonthValue = targetMonth.getMonthValue();
		            
		            QueryWrapper<HomeRecord> query = new QueryWrapper<>();
		            query.eq("home_action_name", action)
		                 .apply("YEAR(home_date) = {0} AND MONTH(home_date) = {1}", 
		                        targetYear, targetMonthValue);
		            result[i][month] = homeRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 过去30天内每天的出行行为计数（按天统计，已翻转每行顺序）
		public int[][] travelCountByLast30Days() {
		    String[] travelModes = {"步行", "地铁", "自行车", "公交", "拼车"};
		    int[][] result = new int[travelModes.length][30];
		    LocalDate today = LocalDate.now();
		    
		    for (int i = 0; i < travelModes.length; i++) {
		        String mode = travelModes[i];
		        for (int day = 0; day < 30; day++) {
		            LocalDate targetDate = today.minusDays(day);
		            QueryWrapper<TravelRecord> query = new QueryWrapper<>();
		            query.eq("travel_mode", mode)
		                 .apply("DATE(travel_date) = {0}", targetDate.toString());
		            result[i][day] = travelRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 过去12个月内每个月的出行行为计数（按月统计，已翻转每行顺序）
		public int[][] travelCountByLast12Months() {
		    String[] travelModes = {"步行", "地铁", "自行车", "公交", "拼车"};
		    int[][] result = new int[travelModes.length][12];
		    LocalDate today = LocalDate.now();
		    
		    for (int i = 0; i < travelModes.length; i++) {
		        String mode = travelModes[i];
		        for (int month = 0; month < 12; month++) {
		            LocalDate targetMonth = today.minusMonths(month);
		            int targetYear = targetMonth.getYear();
		            int targetMonthValue = targetMonth.getMonthValue();
		            
		            QueryWrapper<TravelRecord> query = new QueryWrapper<>();
		            query.eq("travel_mode", mode)
		                 .apply("YEAR(travel_date) = {0} AND MONTH(travel_date) = {1}", 
		                        targetYear, targetMonthValue);
		            result[i][month] = travelRecordMapper.selectCount(query).intValue();
		        }
		    }
		    // 翻转每一行的数据顺序
		    reverseEachRow(result);
		    return result;
		}

		// 翻转二维数组中每一行的顺序
		private void reverseEachRow(int[][] array) {
		    if (array == null || array.length == 0) {
		        return;
		    }
		    
		    for (int i = 0; i < array.length; i++) {
		        int[] row = array[i];
		        if (row == null || row.length <= 1) {
		            continue;
		        }
		        
		        // 翻转当前行
		        int left = 0;
		        int right = row.length - 1;
		        while (left < right) {
		            // 交换元素
		            int temp = row[left];
		            row[left] = row[right];
		            row[right] = temp;
		            // 移动指针
		            left++;
		            right--;
		        }
		    }
		}

}