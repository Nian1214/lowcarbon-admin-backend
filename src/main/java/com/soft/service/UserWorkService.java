package com.soft.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.javassist.expr.NewArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithInfo;
import com.soft.dto.UserWorkWithManage;
import com.soft.dto.WorkManageSelect;
import com.soft.entity.UserInfo;
import com.soft.entity.UserWork;

import com.soft.entity.WorkManage;
import com.soft.mapper.UserInfoMapper;
import com.soft.mapper.UserWorkMapper;
import com.soft.mapper.WorkManageMapper;

@Service
public class UserWorkService {
	@Autowired
	private UserWorkMapper userWorkMapper;
	@Autowired
	private UserInfoMapper userInfoMapper;
	@Autowired 
	private WorkManageMapper workManageMapper;
	
	//动态审核的条件查询
	  public Page<UserWorkWithInfo> workAuditQueryWork(int current,int size,WorkManageSelect select) {
		  QueryWrapper<UserWork> qw=new QueryWrapper<>();
		  qw.orderByDesc("work_release_time");
		  //选择了时间范围
		  if(select.getSelectDate()!=null &&!select.getSelectDate().isEmpty()) {
			    LocalDateTime now = LocalDateTime.now();
		        LocalDateTime startTime;
		        LocalDateTime endTime;
		        switch (select.getSelectDate()) {
	            case "昨日":
	                // 昨日 00:00:00 到 23:59:59
	                startTime = now.minus(1, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
	                endTime = now.minus(1, ChronoUnit.DAYS).withHour(23).withMinute(59).withSecond(59).withNano(999_999_999);
	                break;
	            case "近7天":
	                // 7天前 00:00:00 到 当前时间
	                startTime = now.minus(7, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
	                endTime = now;
	                break;
	            case "近15天":
	                // 15天前 00:00:00 到 当前时间
	                startTime = now.minus(15, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
	                endTime = now;
	                break;
	            default:
	                // 不匹配任何条件时不添加时间筛选
	                startTime = null;
	                endTime = null;
	          }
		        if (startTime != null && endTime != null) {
		            qw.ge("work_release_time", Timestamp.valueOf(startTime)); // 大于等于开始时间
		            qw.le("work_release_time", Timestamp.valueOf(endTime));   // 小于等于结束时间
		        }	 
		  }
		// 审核状态条件
		    if(select.getSelectStatue() != null && !select.getSelectStatue().isEmpty()) {
		        qw.exists("SELECT 1 FROM work_manager wm WHERE wm.work_id = user_work.work_id AND wm.manage_state = '" + select.getSelectStatue() + "'");
		    }
		    
		    // 审核结果条件
		    if(select.getSelectResult() != null && !select.getSelectResult().isEmpty()) {
		        qw.exists("SELECT 1 FROM work_manager wm WHERE wm.work_id = user_work.work_id AND wm.manage_result = '" + select.getSelectResult() + "'");
		    }
		 // 使用分页查询
		    Page<UserWork> page = new Page<>(current, size);
		    Page<UserWork> workPage = userWorkMapper.selectPage(page, qw);
		    List<UserWork> filteredWorks = workPage.getRecords();
		  
		  Page<UserWorkWithInfo> resultPage=new Page<>(current,size);
		  resultPage.setTotal(workPage.getTotal());
		  List<UserWorkWithInfo> lastList=new ArrayList<>();
		  for(UserWork work:filteredWorks) {
			  UserWorkWithInfo dto=new UserWorkWithInfo();
			  dto.setWorkId(work.getWorkId());
			  dto.setWorkImage(work.getWorkImage());
			  dto.setWorkReleaseTime(work.getWorkReleaseTime());
			  dto.setWorkTheme(work.getWorkTheme());
			  dto.setWorkTotalLike(work.getWorkTotalLike());
			  dto.setUserId(work.getUserId());
			  UserInfo userInfo=userInfoMapper.selectById(work.getUserId());
			  dto.setUserAddress(userInfo.getUserAddress());
			  dto.setUserAvatar(userInfo.getUserAvatar());
			  dto.setUserName(userInfo.getUserName());
			  dto.setUserPassword(userInfo.getUserPassword());
			  dto.setUserPhone(userInfo.getUserPhone());
			  dto.setUserRegisterTime(userInfo.getUserRegisterTime());
			  dto.setUserRemark(userInfo.getUserRemark());
			  dto.setUserStatus(userInfo.getUserStatus());
			  QueryWrapper<WorkManage> queryWrapper=new QueryWrapper<>();
			  queryWrapper.eq("work_id", work.getWorkId());
			  WorkManage manage=workManageMapper.selectOne(queryWrapper);
			  dto.setManageState(manage.getManageState());
			  dto.setManageResult(manage.getManageResult());
			  dto.setId(manage.getId());
			  lastList.add(dto);
		  }
		  resultPage.setRecords(lastList);
		  return resultPage;
	  }
	  
	  
	  //统计今日新增动态
	  public Long newWorkCount() {
		QueryWrapper<UserWork> qw=new QueryWrapper<>();
		LocalDateTime now = LocalDateTime.now();
		qw.eq("work_release_time", now);
		return userWorkMapper.selectCount(qw);
	  }

}
