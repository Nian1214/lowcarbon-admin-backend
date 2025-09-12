package com.soft.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.apache.ibatis.builder.ResultMapResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.WorkCommentSelect;
import com.soft.dto.workCommentWithInfo;
import com.soft.entity.UserComment;
import com.soft.entity.UserInfo;
import com.soft.entity.UserWork;
import com.soft.mapper.UserCommentMapper;
import com.soft.mapper.UserInfoMapper;
import com.soft.mapper.UserWorkMapper;

@Service
public class UserCommentService {
	@Autowired
	private UserCommentMapper userCommentMapper;
	@Autowired 
	private UserWorkMapper userWorkMapper;
    @Autowired
    private UserInfoMapper userInfoMapper;
	//根据互动时间查询动态和用户信息
	public Page<workCommentWithInfo> WorkCommentManage(int current, int size, WorkCommentSelect select) {
		QueryWrapper<UserComment> qw=new QueryWrapper<>();
		qw.orderByDesc("comment_date");
		  //选择了时间范围
		  if(select.getSelectDate()!=null &&!select.getSelectDate().isEmpty()) {
			    LocalDateTime now = LocalDateTime.now();
		        LocalDateTime startTime;
		        LocalDateTime endTime;
//		        switch (select.getSelectDate()) {
//	            case "昨日":
//	                // 昨日 00:00:00 到 23:59:59
//	                startTime = now.minus(1, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
//	                endTime = now.minus(1, ChronoUnit.DAYS).withHour(23).withMinute(59).withSecond(59).withNano(999_999_999);
//	                break;
//	            case "近7天":
//	                // 7天前 00:00:00 到 当前时间
//	                startTime = now.minus(7, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
//	                endTime = now;
//	                break;
//	            case "近15天":
//	                // 15天前 00:00:00 到 当前时间
//	                startTime = now.minus(15, ChronoUnit.DAYS).withHour(0).withMinute(0).withSecond(0).withNano(0);
//	                endTime = now;
//	                break;
//	            default:
//	                // 不匹配任何条件时不添加时间筛选
//	                startTime = null;
//	                endTime = null;
//	          }
		        switch (select.getSelectDate()) {
	            case "昨日":
	                qw.apply("DATE(comment_date) = DATE_SUB(CURDATE(), INTERVAL 1 DAY)");
	                break;
	            case "近7天":
	                qw.apply("comment_date >= DATE_SUB(NOW(), INTERVAL 7 DAY)");
	                break;
	            case "近15天":
	                qw.apply("comment_date >= DATE_SUB(NOW(), INTERVAL 15 DAY)");
	                break;
	            default:
	                break;
	        }
//		        System.out.println("时间范围: " + startTime + " 到 " + endTime);
//		        if (startTime != null && endTime != null) {
//		            qw.ge("comment_date", Timestamp.valueOf(startTime)); // 大于等于开始时间
//		            qw.le("comment_date", Timestamp.valueOf(endTime));   // 小于等于结束时间
//		        }	 
		  }
     	 
     	// System.out.println("时间列表: " +listOne);
//		  List<UserComment> ListTwo=new ArrayList<>();
		  //如果选择了处理状态
		  if(select.getManageStatus()!=null&&!select.getManageStatus().isEmpty()) {
			  qw.eq("comment_status",select.getManageStatus());
//			  for(UserComment comment:listOne) {
//				  QueryWrapper<UserComment> workqw=new QueryWrapper<>();
//				  workqw.eq("comment_id", comment.getCommentId()).eq("comment_status",select.getManageStatus());
//				  UserComment userComment=userCommentMapper.selectOne(workqw);
//			      if(userComment!=null) {
//			    	  ListTwo.add(userComment);
//			      }
//			  }
		  }
		  List<UserComment> listOne=userCommentMapper.selectList(qw);
//		  //没选择处理状态
//		  else {
//			ListTwo=listOne;
//		  }
		  Page<UserComment> page = new Page<>(current, size);
		  Page<UserComment> commentPage = userCommentMapper.selectPage(page, qw); // 这里用selectPage
		  List<UserComment> ListTwo = commentPage.getRecords(); // 这里就是最终过滤后的列表
		  Page<workCommentWithInfo> resultPage=new Page<>(current,size);
		  List<workCommentWithInfo> lastList=new ArrayList<>();
		  for(UserComment comment:ListTwo) {
			  workCommentWithInfo result=new workCommentWithInfo();
			  result.setCommentId(comment.getCommentId());
			  result.setCommentUserId(comment.getCommentUserId());;
			  result.setBeCommentedUserId(comment.getBeCommentedUserId());
			  result.setBeCommentedWorkId(comment.getBeCommentedWorkId());
			  result.setCommentContent(comment.getCommentContent());
			  result.setCommentDate(comment.getCommentDate());
			  result.setCommentStatus(comment.getCommentStatus());
			  UserWork userWork=userWorkMapper.selectById(comment.getBeCommentedWorkId());
			  result.setWorkId(userWork.getWorkId());
			  result.setWorkImage(userWork.getWorkImage());
			  result.setWorkTheme(userWork.getWorkTheme());
			  UserInfo commentUser=userInfoMapper.selectById(comment.getCommentUserId());
			  result.setCommentUserId(commentUser.getUserId());
			  result.setCommentuserName(commentUser.getUserName());
			  result.setCommentuserPhone(commentUser.getUserPhone());
			 // result.setCommentuserName(commentUser.getUserPhone());
			  UserInfo beCommentUser=userInfoMapper.selectById(comment.getBeCommentedUserId());
			  result.setBeCommentedUserId(beCommentUser.getUserId());
			  result.setBeCommentuserName(beCommentUser.getUserName());
			  result.setBeCommentuserPhone(beCommentUser.getUserPhone());
			 // result.setBeCommentuserName(beCommentUser.getUserName());
			  lastList.add(result);
		  }
		  resultPage.setTotal(listOne.size());
		  resultPage.setRecords(lastList);
		return resultPage;
	}
}
