package com.soft.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.UserInfo;
import com.soft.service.PersonalService;

@CrossOrigin

@RestController
@RequestMapping("/Personal")
public class PersonalController {
	@Autowired
	private PersonalService personalService;
	@RequestMapping("/queryUserList")
	public Page<UserInfo> listPage(
			@RequestParam int current,
			@RequestParam int size,
			@RequestParam(required = false ,defaultValue = "") String keyword,
			@RequestParam(required = false,defaultValue = "") String userPhone,
			@RequestParam(required = false,defaultValue = "") String nickname,
			@RequestParam(required = false,defaultValue = "") String phone,
			@RequestParam(required = false,defaultValue = "") String userStatus,
			@RequestParam(required = false,defaultValue = "") String startTime,
			@RequestParam(required = false,defaultValue = "") String endTime) {
		
		// 创建查询条件Map
		Map<String, Object> params = new HashMap<>();
		params.put("keyword", keyword);
		params.put("userPhone", userPhone);
		params.put("nickname", nickname);
		params.put("phone", phone);
		params.put("userStatus", userStatus);
		params.put("startTime", startTime);
		params.put("endTime", endTime);
		
		return personalService.listPage(current, size, params);
	}
	  
	  @RequestMapping("/updateUserStatus")
	  public int updateUserStatus(int userId,String status,String remark) {
		  int num=personalService.updateUserStatus(userId,status,remark);
		  return num;
	  }
	  @RequestMapping("/deleteUser")
	  public int deleteUser(int userId) {
		  return personalService.deleteUser(userId);
	  }
	 
	  
	  @RequestMapping("/batchUpdateStatus")
	  public  Map<String,String> batchUpdateStatus(@RequestBody List<Map<String,Object>> tableStatus) {

		  int count=personalService.batchUpdateStatus(tableStatus);
			Map<String,String>rest=new HashMap<>();
			if(count==tableStatus.size()) {
				rest.put("state", "success");
				rest.put("message", "成功禁用"+count+"个用户");
			}
			else {
				rest.put("state", "error");
				rest.put("message", "禁用出现错误，有"+(tableStatus.size()-count)+"个用户没有禁用");
			}
			return rest;
	  }

	  @RequestMapping("/batchUpdateStatusEnable")
	  public Map<String,String> batchUpdateStatusEnable(@RequestBody List<Map<String,Object>> tableStatus){
	  int count=personalService.batchUpdateStatusEnable(tableStatus);
		Map<String,String>rest=new HashMap<>();
		if(count==tableStatus.size()) {
			rest.put("state", "success");
			rest.put("message", "成功启用"+count+"个用户");
		}
		else {
			rest.put("state", "error");
			rest.put("message", "启用出现错误，有"+(tableStatus.size()-count)+"个用户没有启用");
		}
		return rest;
	  }
	  
	  @RequestMapping("/queryOneUser")
	  public UserInfo queryOneUser(int userId) {
		  return personalService.queryUserById(userId);
	  }
	  
	  @RequestMapping("/updateUserAll")
	  public int updateUserAll(int userId,String userStatus,String userRemark,String userAddress,String userPhone,String userName) {
		  int num=personalService.updateUserAll( userId, userStatus, userRemark, userAddress, userPhone, userName);
		  return num;
	  }
	  
	//输入userid，返回用户总积分
		@RequestMapping("/nowTotalCarbonEmission")
		public int nowTotalCarbonEmission(int userId) {
			int re=personalService.nowTotalCarbonEmission(userId);
			return re;
		}
		
		  // 新增：查询今天注册的用户数量
	    @RequestMapping("/todayNewUsers")
	    public int getTodayNewUsers() {
	        return personalService.getTodayNewUsers();
	    }
	    @RequestMapping("/resetPassword")
		  public int resetPassword(int userId,String newPassword) {
			  int num=personalService.resetPassword(userId,newPassword);
			  return num;
		  }
}
