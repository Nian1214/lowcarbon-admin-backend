package com.soft.service;

import java.sql.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.time.temporal.WeekFields;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.soft.entity.HomeRecord;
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
	
	public long queryrecords() {
		long num;
		LocalDate today = LocalDate.now();

        LocalDate monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        LocalDate sunday = monday.plusDays(6);
        
        Date startDate = java.sql.Date.valueOf(monday);
        Date endDate = java.sql.Date.valueOf(sunday);        
        
        QueryWrapper<HomeRecord> homeqw = new QueryWrapper<>();
        homeqw.between("home_date", startDate, endDate);
        
        QueryWrapper<TravelRecord> travelqw = new QueryWrapper<>();     
        travelqw.between("travel_date", startDate, endDate);
        
        long weekHomeCount = homerecordmapper.selectCount(homeqw);
        long weekTravelCount = travelrecordmapper.selectCount(travelqw);
        
        num = weekHomeCount + weekTravelCount;
        System.out.println(weekHomeCount);
        System.out.println(weekTravelCount);
        return num;
	}
}
