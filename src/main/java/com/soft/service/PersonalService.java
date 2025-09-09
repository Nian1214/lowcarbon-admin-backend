package com.soft.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.CarbonAccount;
import com.soft.entity.UserInfo;
import com.soft.mapper.CarbonAccountMapper;
import com.soft.mapper.UserInfoMapper;

@Service
public class PersonalService {
	@Autowired
	private UserInfoMapper userInfoMapper;
	@Autowired
	private CarbonAccountMapper carbonAccountMapper;

	public Page<UserInfo> listPage(int current, int size, Map<String, Object> params) {
    	Page<UserInfo> page = new Page<>(current, size);
    	QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
    	
    	// 关键词搜索（用户账号/昵称/手机号）
    	String keyword = (String) params.get("keyword");
    	if (keyword != null && !keyword.isEmpty()) {
    		queryWrapper.and(wrapper -> wrapper
    				.like("user_phone", keyword)
    				.or().like("user_name", keyword)
    				.or().like("user_phone", keyword));
    	}
    	
    	// 用户账号精确搜索
    	String userPhone = (String) params.get("userPhone");
    	if (userPhone != null && !userPhone.isEmpty()) {
    		queryWrapper.like("user_phone", userPhone);
    	}
    	
    	// 昵称精确搜索
    	String nickname = (String) params.get("nickname");
    	if (nickname != null && !nickname.isEmpty()) {
    		queryWrapper.like("user_name", nickname);
    	}
    	
    	// 手机号精确搜索
    	String phone = (String) params.get("phone");
    	if (phone != null && !phone.isEmpty()) {
    		queryWrapper.like("user_phone", phone);
    	}
    	
    	// 状态筛选
    	String userStatus = (String) params.get("userStatus");
    	if (userStatus != null && !userStatus.isEmpty()) {
    		queryWrapper.eq("user_status", userStatus);
    	}
    	
    	// 注册时间范围筛选
    	String startTime = (String) params.get("startTime");
    	String endTime = (String) params.get("endTime");
    	if (startTime != null && !startTime.isEmpty()) {
    		queryWrapper.ge("user_register_time", startTime);
    	}
    	if (endTime != null && !endTime.isEmpty()) {
    		queryWrapper.le("user_register_time", endTime);
    	}
    	
    	// 默认按注册时间倒序排序
    	queryWrapper.orderByDesc("user_register_time");
    	
    	return userInfoMapper.selectPage(page, queryWrapper);
    }
	
	//更新账户状态
	public int updateUserStatus(int userId,String status,String remark) {
		UpdateWrapper<UserInfo> uw=new UpdateWrapper<>();
		uw.eq("user_id", userId);
		  UserInfo user=new UserInfo();
		  user.setUserStatus(status);
		  user.setUserRemark(remark);
		  int num=userInfoMapper.update(user,uw);
		  return num;
	}
	
	//删除用户
	public int deleteUser(int userId) {
		int num=userInfoMapper.deleteById(userId);
		return num;
	}
	
	//批量禁用账户
	public int batchUpdateStatus(@RequestBody List<Map<String,Object>> tableStatus){
		int count=0;
		if(tableStatus!=null) {
			 
			for(int i=0;i<tableStatus.size();i++) {
				String id=tableStatus.get(i).get("userId").toString();
				UserInfo user=new UserInfo();
				UpdateWrapper<UserInfo> uw=new UpdateWrapper<>();
				 uw.eq("user_id", id);
				  user.setUserStatus("禁用");
				  int num=userInfoMapper.update(user,uw);
				count+=num;
			}
		}
		return count;
		
	}
	//批量启用账户
		public int batchUpdateStatusEnable(@RequestBody List<Map<String,Object>> tableStatus){
			int count=0;
			if(tableStatus!=null) {
				 
				for(int i=0;i<tableStatus.size();i++) {
					String id=tableStatus.get(i).get("userId").toString();
					UserInfo user=new UserInfo();
					UpdateWrapper<UserInfo> uw=new UpdateWrapper<>();
					 uw.eq("user_id", id);
					  user.setUserStatus("正常");
					  int num=userInfoMapper.update(user,uw);
					count+=num;
				}
			}
			return count;
			
		}
		
		//根据用户id获取用户信息
		public UserInfo queryUserById(int userId) {
			return userInfoMapper.selectById(userId);
		}
		
		//更新用户所有信息
		public int updateUserAll(int userId,String status,String remark,String userAddress,String userPhone,String userName) {
			UpdateWrapper<UserInfo> uw=new UpdateWrapper<>();
			uw.eq("user_id", userId);
			  UserInfo user=new UserInfo();
			  user.setUserStatus(status);
			  user.setUserRemark(remark);
			  user.setUserName(userName);
			  user.setUserAddress(userAddress);
			  user.setUserPhone(userPhone);
			  int num=userInfoMapper.update(user,uw);
			  return num;
		}
		
		//根据用户Id查询总积分
		public int nowTotalCarbonEmission(int userId) {
			int re = 0;
			QueryWrapper<CarbonAccount> queryWrapper = new QueryWrapper<>();
			queryWrapper.eq("user_id",userId);
			CarbonAccount carbonAccount=carbonAccountMapper.selectOne(queryWrapper);
			
		    BigDecimal newca = carbonAccount.getTotalCarbonEmission();
		    re = newca.intValue();
			return re;
		}
		
		 public int getTodayNewUsers() {
		        // 获取今天的日期（格式：yyyy-MM-dd）
		        LocalDate today = LocalDate.now();
		        String todayStr = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		        
		        // 查询今天注册的用户数量
		        return userInfoMapper.countUsersByRegisterDate(todayStr);
		    }
		//更新账户状态
			public int resetPassword(int userId,String newPassword) {
				UpdateWrapper<UserInfo> uw=new UpdateWrapper<>();
				uw.eq("user_id", userId);
				  UserInfo user=new UserInfo();
				  user.setUserPassword(newPassword);
				  int num=userInfoMapper.update(user,uw);
				  return num;
			}
}
