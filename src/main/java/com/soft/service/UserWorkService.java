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
	@Autowired WorkManageMapper workManageMapper;
	 
	//根据发布时间查询所有动态,返回动态信息和用户信息(没用了，待删除)
//	  public Page<UserWorkWithInfo> queryAll(int current,int size) {
//		  Page<UserWork> page=new Page<>(current,size);
//		  QueryWrapper<UserWork> qw=new QueryWrapper<>();
//		  qw.orderByDesc("work_release_time");
//		  Page<UserWork> userWorkPage=userWorkMapper.selectPage(page, qw);
//		  Page<UserWorkWithInfo> resultPage=new Page<>(current,size);
//		  resultPage.setTotal(userWorkPage.getTotal());
//		  List<UserWorkWithInfo> resultList=new ArrayList<>();
//		  for(UserWork work:userWorkPage.getRecords()) {
//			  UserWorkWithInfo dto=new UserWorkWithInfo();
//			  dto.setWorkId(work.getWorkId());
//			  dto.setWorkImage(work.getWorkImage());
//			  dto.setWorkReleaseTime(work.getWorkReleaseTime());
//			  dto.setWorkTheme(work.getWorkTheme());
//			  dto.setWorkTotalLike(work.getWorkTotalLike());
//			  dto.setUserId(work.getUserId());
//			  UserInfo userInfo=userInfoMapper.selectById(work.getUserId());
//			  dto.setUserAddress(userInfo.getUserAddress());
//			  dto.setUserAvatar(userInfo.getUserAvatar());
//			  dto.setUserName(userInfo.getUserName());
//			  dto.setUserPassword(userInfo.getUserPassword());
//			  dto.setUserPhone(userInfo.getUserPhone());
//			  dto.setUserRegisterTime(userInfo.getUserRegisterTime());
//			  dto.setUserRemark(userInfo.getUserRemark());
//			  dto.setUserStatus(userInfo.getUserStatus());
//			  QueryWrapper<WorkManage> queryWrapper=new QueryWrapper<>();
//			  queryWrapper.eq("work_id", work.getWorkId());
//			  WorkManage manage=workManageMapper.selectOne(queryWrapper);
//			  dto.setManageState(manage.getManageState());
//			  resultList.add(dto);
//		  }
//		  
//		resultPage.setRecords(resultList);
//		return resultPage;
//		
//	}
	
	
	//动态审核的条件查询
	  public Page<UserWorkWithInfo> workAuditQueryWork(int current,int size,WorkManageSelect select) {
		 // Page<UserWork> page=new Page<>(current,size);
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
		  List<UserWork> listOne=userWorkMapper.selectList(qw);
		//  Page<UserWork> userWorkPage=userWorkMapper.selectPage(page, qw);
		  List<UserWork> Listtwo=new ArrayList<>();
		  //选择审核状态
		  if(select.getSelectStatue()!=null&&!select.getSelectStatue().isEmpty()) {
			  
			  for(UserWork work:listOne) {
				  QueryWrapper<WorkManage> manageWrapper=new QueryWrapper<>();
				  manageWrapper.eq("work_id", work.getWorkId());
				  if("已审核".equals(select.getSelectStatue())) {
					  //已经审核的
					  manageWrapper.eq("manage_state",select.getSelectStatue());
					  //选择了审核结果
					  if(select.getSelectResult()!=null&&!select.getSelectResult().isEmpty()) {
						  manageWrapper.eq("manage_result", select.getSelectResult());
						  WorkManage manage=workManageMapper.selectOne(manageWrapper);
						  if(manage!=null) {
							  Listtwo.add(work);
						  }
					  }
					  //没有选择审核结果
					  else {
						  WorkManage manage=workManageMapper.selectOne(manageWrapper);
						  if(manage!=null) {
							  Listtwo.add(work);
						  }
					  }
					 
				  }  
				  //选择了未审核
				   else if("未审核".equals(select.getSelectStatue())){
					  manageWrapper.eq("manage_state",select.getSelectStatue());
					  WorkManage manage=workManageMapper.selectOne(manageWrapper);
					  if(select.getSelectResult()!=null&&!select.getSelectResult().isEmpty()) {
					
						  return null;
				
					  }
					  else {
						  if(manage!=null) {
							  Listtwo.add(work);
						  }
					  }
				  }
				  
			  }
			
		  }
		  //没选择审核状态
		  else {
			  Listtwo=listOne;
		  }
		  //只选择了审核结果
		  List<UserWork> ListThree=new ArrayList<>();
		  if(select.getSelectResult()!=null&&!select.getSelectResult().isEmpty()) {
			  for(UserWork work:listOne) {
				  QueryWrapper<WorkManage> manageWrapper=new QueryWrapper<>();
				  manageWrapper.eq("work_id", work.getWorkId()).eq("manage_result", select.getSelectResult());
				  WorkManage manage=workManageMapper.selectOne(manageWrapper);
				  if(manage!=null) {
					  ListThree.add(work);
				  }
			  }
		  }
		  else {
			  ListThree=Listtwo;
		  }
		  
		  Page<UserWorkWithInfo> resultPage=new Page<>(current,size);
		 // resultPage.setTotal(userWorkPage.getTotal());
		  resultPage.setTotal(ListThree.size());
		  List<UserWorkWithInfo> lastList=new ArrayList<>();
		  for(UserWork work:ListThree) {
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
		 // resultPage.setTotal(lastList.size());
		  resultPage.setRecords(lastList);
		  resultPage.setCurrent(current);
		  resultPage.setSize(size);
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
