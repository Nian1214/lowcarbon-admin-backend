package com.soft.service;

import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.soft.entity.HomeRecord;
import com.soft.entity.RecordCount;
import com.soft.entity.TravelRecord;
import com.soft.mapper.HomeRecordMapper;
import com.soft.mapper.TravelRecordMapper;

@Service
public class UserInfoQueryService {
    private static final Logger logger = LoggerFactory.getLogger(UserInfoQueryService.class);
    
    @Autowired
	private HomeRecordMapper homerecordmapper;
	@Autowired
	private TravelRecordMapper travelrecordmapper;
	
	/**
	 * 根据时间范围查询家庭记录和出行记录数量
	 * @param timeRange 时间范围：week（本周）、month（本月）、year（本年）
	 * @return 包含家庭记录和出行记录数量的对象
	 */
	public RecordCount queryRecordsByTimeRange(String timeRange) {
		LocalDate today = LocalDate.now();
        Date startDate = null;
        Date endDate = null;
        
        // 根据不同时间范围计算起止日期
        switch (timeRange) {
            case "week":
                // 计算本周的起止日期（周一到周日）
                LocalDate monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate sunday = monday.plusDays(6);
                startDate = java.sql.Date.valueOf(monday);
                endDate = java.sql.Date.valueOf(sunday);
                break;
            case "month":
                // 计算本月的起止日期
                LocalDate firstDayOfMonth = today.withDayOfMonth(1);
                LocalDate lastDayOfMonth = today.with(TemporalAdjusters.lastDayOfMonth());
                startDate = java.sql.Date.valueOf(firstDayOfMonth);
                endDate = java.sql.Date.valueOf(lastDayOfMonth);
                break;
            case "year":
                // 计算本年的起止日期
                LocalDate firstDayOfYear = today.withDayOfYear(1);
                LocalDate lastDayOfYear = today.with(TemporalAdjusters.lastDayOfYear());
                startDate = java.sql.Date.valueOf(firstDayOfYear);
                endDate = java.sql.Date.valueOf(lastDayOfYear);
                break;
            default:
                // 默认查询本周
                LocalDate defaultMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate defaultSunday = defaultMonday.plusDays(6);
                startDate = java.sql.Date.valueOf(defaultMonday);
                endDate = java.sql.Date.valueOf(defaultSunday);
                break;
        }
        
        // 查询家庭记录
        QueryWrapper<HomeRecord> homeqw = new QueryWrapper<>();
        homeqw.between("home_date", startDate, endDate);
        long homeRecordCount = homerecordmapper.selectCount(homeqw);
        
        // 查询出行记录
        QueryWrapper<TravelRecord> travelqw = new QueryWrapper<>();     
        travelqw.between("travel_date", startDate, endDate);
        long travelRecordCount = travelrecordmapper.selectCount(travelqw);
        
        logger.info("查询时间范围: {}", timeRange);
        logger.info("起始日期: {}, 结束日期: {}", startDate, endDate);
        logger.info("家庭记录数量: {}, 出行记录数量: {}", homeRecordCount, travelRecordCount);
        
        return new RecordCount(homeRecordCount, travelRecordCount);
	}
	
	// 保留原有的查询方法以兼容旧代码
	public long queryrecords() {
		RecordCount recordCount = queryRecordsByTimeRange("week");
		return recordCount.getHomeRecordCount() + recordCount.getTravelRecordCount();
	}
}
