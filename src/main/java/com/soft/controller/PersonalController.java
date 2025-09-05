package com.soft.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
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
		
		 public Page<UserInfo> listPage(int current,int size){
			return personalService.listPage(current,size);
		}
}
