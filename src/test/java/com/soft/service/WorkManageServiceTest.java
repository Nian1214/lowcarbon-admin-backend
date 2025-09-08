package com.soft.service;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithInfo;
import com.soft.dto.WorkManageRequest;
import com.soft.dto.WorkManageSelect;

@SpringBootTest
public class WorkManageServiceTest {
	@Autowired
	private WorkManageService workManageService;
	@Autowired  UserWorkService userWorkService;
	//@Test
	public void queryUserById() {
		WorkManageRequest select1=new WorkManageRequest();
		WorkManageSelect select=new WorkManageSelect();
		select.setSelectDate("近15天");
		select.setSelectStatue("已审核");
		select1.setCurrent(1);
		select1.setSize(5);
		select1.setSelect(select);
		Page<UserWorkWithInfo> userInfo=userWorkService.workAuditQueryWork(1,2,select);
		System.out.println(userInfo);
	}
	@Test
	public void num() {
		Long numLong=userWorkService.newWorkCount();
		long num=workManageService.errorWork();
		System.out.println(num);
	}
}
