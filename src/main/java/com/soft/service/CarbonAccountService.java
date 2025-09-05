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
}