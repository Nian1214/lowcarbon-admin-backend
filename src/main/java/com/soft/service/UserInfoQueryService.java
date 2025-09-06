package com.soft.service;

import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
	
	public Map<String,Long> queryRecordsByTimeRange(String timeRange) {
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
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayWeekly);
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
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayMonth);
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
                    homeRecordCount = homerecordmapper.selectCount(homeqw);                   
                    travelqw.between("travel_date", startDate, endDate);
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
                	nextdayWeekly=mondaydefault.plusDays(i);
                	homeqw.eq("home_date", nextdayWeekly);
                	homeRecordCount=homeRecordCount+homerecordmapper.selectCount(homeqw);
                	travelqw.eq("travel_date", nextdayWeekly);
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
	
}
