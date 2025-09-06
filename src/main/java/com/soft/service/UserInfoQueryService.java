package com.soft.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.soft.entity.HomeRecord;
import com.soft.entity.TravelRecord;
import com.soft.mapper.HomeRecordMapper;
import com.soft.mapper.TravelRecordMapper;

@Service
public class UserInfoQueryService {   
    @Autowired
	private HomeRecordMapper homerecordmapper;
	@Autowired
	private TravelRecordMapper travelrecordmapper;
	
	public Map<String,Long> queryRecordsByTimeRange(String timeRange,int userId) {
		LocalDate today = LocalDate.now();
        Date startDate = null;
        Date endDate = null;
        
        Map<String,Long> map=new LinkedHashMap<>();
        // 查询家庭记录
        QueryWrapper<HomeRecord> homeqw = new QueryWrapper<>();
      
        // 查询出行记录
        QueryWrapper<TravelRecord> travelqw = new QueryWrapper<>();     
        
        long homeRecordCount=0;
        long travelRecordCount =0;
        // 根据不同时间范围计算起止日期
        switch (timeRange) {
            case "week":
                // 计算本周的起止日期（周一到周日）
                LocalDate monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate nextdayWeekly;
                for(int i=0;i<7;i++) {
                	nextdayWeekly=monday.plusDays(i);
                	homeqw.eq("home_date", nextdayWeekly);
                	homeqw.eq("user_id", userId);
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayWeekly);
                	travelqw.eq("user_id", userId);
                	travelRecordCount=travelRecordCount+travelrecordmapper.selectCount(travelqw);
                	map.put("星期"+(i+1), homeRecordCount+travelRecordCount);
                	homeqw.clear();
                	travelqw.clear();
                	homeRecordCount=0;
                	travelRecordCount=0;
                }
                break;
            case "month":
                // 计算本月的起止日期
                LocalDate firstDayOfMonth = today.withDayOfMonth(1);
                LocalDate nextdayMonth;
                for(int i=0;i<32;i++) {
                	nextdayMonth=firstDayOfMonth.plusDays(i);
                	homeqw.eq("home_date", nextdayMonth);
                	homeqw.eq("user_id", userId);
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayMonth);
                	travelqw.eq("user_id", userId);
                	travelRecordCount=travelRecordCount+travelrecordmapper.selectCount(travelqw);
                	map.put((i+1)+"号", homeRecordCount+travelRecordCount);
                	homeqw.clear();
                	travelqw.clear();
                	homeRecordCount=0;
                	travelRecordCount=0;
                }
                break;
            case "year":
                // 计算本年的起止日期
            	for (int month = 1; month <= 12; month++) {
                    LocalDate firstDayYearly = LocalDate.of(today.getYear(), month, 1);
                    LocalDate lastDayYearly = firstDayYearly.plusMonths(1).minusDays(1);                    
                    startDate = java.sql.Date.valueOf(firstDayYearly);
                    endDate = java.sql.Date.valueOf(lastDayYearly);                 
                    homeqw.between("home_date", startDate, endDate);
                    homeqw.eq("user_id", userId);
                    homeRecordCount = homerecordmapper.selectCount(homeqw);                   
                    travelqw.between("travel_date", startDate, endDate);
                    travelqw.eq("user_id", userId);
                    travelRecordCount = travelrecordmapper.selectCount(travelqw);
                    map.put("第"+month+"月", homeRecordCount+travelRecordCount);
                    homeqw.clear();
                    travelqw.clear();
                    homeRecordCount=0;
                	travelRecordCount=0;
                }
                break;
            default:
                // 默认查询本周
            	LocalDate mondaydefault = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate nextdayWeeklydefault;
                for(int i=0;i<7;i++) {
                	nextdayWeeklydefault=mondaydefault.plusDays(i);
                	homeqw.eq("home_date", nextdayWeeklydefault);
                	homeqw.eq("user_id", userId);
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayWeeklydefault);
                	travelqw.eq("user_id", userId);
                	travelRecordCount=travelRecordCount+travelrecordmapper.selectCount(travelqw);
                	map.put("星期"+(i+1), homeRecordCount+travelRecordCount);
                	homeqw.clear();
                	travelqw.clear();
                	homeRecordCount=0;
                	travelRecordCount=0;
                }
                break;
        }
        return map;
       
	}
	
	public Map<String, BigDecimal> queryCarbonReductionByTimeRange(String timeRange,int userId) {
	    LocalDate today = LocalDate.now();
	    Date startDate = null;
	    Date endDate = null;

	    Map<String, BigDecimal> map = new LinkedHashMap<>();
	    QueryWrapper<HomeRecord> homeqw = new QueryWrapper<>();
	    QueryWrapper<TravelRecord> travelqw = new QueryWrapper<>();

	    // 根据不同时间范围计算起止日期
	    switch (timeRange) {
	        case "week":
	            LocalDate monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
	            for (int i = 0; i < 7; i++) {
	                LocalDate currentDay = monday.plusDays(i);
	                homeqw.eq("home_date", currentDay);
	                homeqw.eq("user_id", userId);
	                // 1. 查询当天所有家庭记录（改用selectList）
	                List<HomeRecord> homeRecords = homerecordmapper.selectList(homeqw);
	                // 2. 累加所有家庭记录的碳减排量
	                BigDecimal homeTotal = homeRecords.stream()
	                        .map(record -> record.getHomeCarbonReduction() != null ? record.getHomeCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                travelqw.eq("travel_date", currentDay);
	                travelqw.eq("user_id", userId);
	                // 同理处理出行记录
	                List<TravelRecord> travelRecords = travelrecordmapper.selectList(travelqw);
	                BigDecimal travelTotal = travelRecords.stream()
	                        .map(record -> record.getTravelCarbonReduction() != null ? record.getTravelCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                // 总减排量
	                BigDecimal total = homeTotal.add(travelTotal);
	                map.put("星期" + (i + 1), total);

	                homeqw.clear();
	                travelqw.clear();
	            }
	            break;

	        case "month":
	            LocalDate firstDayOfMonth = today.withDayOfMonth(1);
	            // 获取当月实际天数（避免循环32次导致无效日期）
	            int totalDays = firstDayOfMonth.lengthOfMonth();
	            for (int i = 0; i < totalDays; i++) {
	                LocalDate currentDay = firstDayOfMonth.plusDays(i);
	                homeqw.eq("home_date", currentDay);
	                homeqw.eq("user_id", userId);
	                List<HomeRecord> homeRecords = homerecordmapper.selectList(homeqw);
	                BigDecimal homeTotal = homeRecords.stream()
	                        .map(record -> record.getHomeCarbonReduction() != null ? record.getHomeCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                travelqw.eq("travel_date", currentDay);
	                travelqw.eq("user_id", userId);
	                List<TravelRecord> travelRecords = travelrecordmapper.selectList(travelqw);
	                BigDecimal travelTotal = travelRecords.stream()
	                        .map(record -> record.getTravelCarbonReduction() != null ? record.getTravelCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                map.put((i + 1) + "号", homeTotal.add(travelTotal));
	                homeqw.clear();
	                travelqw.clear();
	            }
	            break;

	        case "year":
	            for (int month = 1; month <= 12; month++) {
	                LocalDate firstDayYearly = LocalDate.of(today.getYear(), month, 1);
	                LocalDate lastDayYearly = firstDayYearly.plusMonths(1).minusDays(1);
	                startDate = java.sql.Date.valueOf(firstDayYearly);
	                endDate = java.sql.Date.valueOf(lastDayYearly);

	                homeqw.between("home_date", startDate, endDate);
	                homeqw.eq("user_id", userId);
	                List<HomeRecord> homeRecords = homerecordmapper.selectList(homeqw);
	                BigDecimal homeTotal = homeRecords.stream()
	                        .map(record -> record.getHomeCarbonReduction() != null ? record.getHomeCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                travelqw.between("travel_date", startDate, endDate);
	                travelqw.eq("user_id", userId);
	                List<TravelRecord> travelRecords = travelrecordmapper.selectList(travelqw);
	                BigDecimal travelTotal = travelRecords.stream()
	                        .map(record -> record.getTravelCarbonReduction() != null ? record.getTravelCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                map.put("第" + month + "月", homeTotal.add(travelTotal));
	                homeqw.clear();
	                travelqw.clear();
	            }
	            break;

	        default:
	            // 同week逻辑
	            LocalDate mondayDefault = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
	            for (int i = 0; i < 7; i++) {
	                LocalDate currentDay = mondayDefault.plusDays(i);
	                homeqw.eq("home_date", currentDay);
	                homeqw.eq("user_id", userId);
	                List<HomeRecord> homeRecords = homerecordmapper.selectList(homeqw);
	                BigDecimal homeTotal = homeRecords.stream()
	                        .map(record -> record.getHomeCarbonReduction() != null ? record.getHomeCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                travelqw.eq("travel_date", currentDay);
	                travelqw.eq("user_id", userId);
	                List<TravelRecord> travelRecords = travelrecordmapper.selectList(travelqw);
	                BigDecimal travelTotal = travelRecords.stream()
	                        .map(record -> record.getTravelCarbonReduction() != null ? record.getTravelCarbonReduction() : BigDecimal.ZERO)
	                        .reduce(BigDecimal.ZERO, BigDecimal::add);

	                map.put("星期" + (i + 1), homeTotal.add(travelTotal));
	                homeqw.clear();
	                travelqw.clear();
	            }
	            break;
	    }
	    return map;
	}
	
	

}
