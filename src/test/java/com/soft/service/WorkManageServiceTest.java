package com.soft.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithInfo;
import com.soft.dto.WorkCommentSelect;
import com.soft.dto.WorkManageRequest;
import com.soft.dto.WorkManageSelect;
import com.soft.dto.workCommentWithInfo;

@SpringBootTest
public class WorkManageServiceTest {
	@Autowired
	private WorkManageService workManageService;
	@Autowired  
	private UserWorkService userWorkService;
	@Autowired
	private UserCommentService userCommentService;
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
		int current=1;
		int size=5;
		WorkCommentSelect select=new WorkCommentSelect();
		select.setSelectDate("近15天");
		//select.setManageStatus("1");
		Page<workCommentWithInfo> page=userCommentService.WorkCommentManage(current, size, select);
		System.out.println(page.getRecords());
		 LocalDateTime now = LocalDateTime.now();
		 System.out.println("时间是："+now);
	}
}
