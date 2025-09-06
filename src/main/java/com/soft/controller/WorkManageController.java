package com.soft.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithInfo;
import com.soft.dto.UserWorkWithManage;
import com.soft.dto.WorkManageRequest;
import com.soft.dto.WorkManageSelect;
import com.soft.entity.UserInfo;
import com.soft.entity.UserWork;


import com.soft.service.UserWorkService;
import com.soft.service.WorkManageService;


@RestController
@RequestMapping("/WorkManage")
@CrossOrigin
public class WorkManageController {
	@Autowired
	private WorkManageService workManageService;
	@Autowired
	private UserWorkService userWorkService;
	
	//根据发布时间查询所有作品列表（要返回用户信息）
		@GetMapping("/queryAllWorkWithInfo")
		public Page<UserWorkWithInfo> queryAllWorkWithInfo(int current,int size){
			return userWorkService.queryAll(current,size);
		}
	//根据审核状态查询所有作品
		@GetMapping("/queryWorkByState")
		public List<Map<String, String>> queryWorkByState(String workState){
			return workManageService.queryWorkByState(workState);
		}
		
    //根据审核结果查询所有作品
		@GetMapping("/queryWorkByResult")
		public List<Map<String, String>> queryWorkByResult(String manageResult){
			return workManageService.queryWorkByResult(manageResult);
		}
	//根据处理时间查询所有动态,返回动态信息和处理信息
		@GetMapping("/queryAllWorkWithManage")
		public Page<UserWorkWithManage> queryAllWorkWithManage(int current,int size){
			return workManageService.queryAllWithManage(current,size);
		}
	  //动态审核的条件查询
		@RequestMapping("/workAuditQueryWork")
		public Page<UserWorkWithInfo> workAuditQueryWork(@RequestBody WorkManageRequest select){
			int current=select.getCurrent();
			int size=select.getSize();
			WorkManageSelect select2=select.getSelect();
			return userWorkService.workAuditQueryWork(current,size,select2);
		}
	//统计作品状态数量
		@RequestMapping("/statueCount")
		public int statueCount(String statue) {
			return workManageService.statueCount(statue);
		}
}
