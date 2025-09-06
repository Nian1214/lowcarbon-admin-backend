package com.soft.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;import java.util.stream.Collector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithManage;
import com.soft.dto.WorkManageSelect;
import com.soft.entity.UserWork;

import com.soft.entity.WorkManage;
import com.soft.mapper.UserWorkMapper;
import com.soft.mapper.WorkManageMapper;

@Service
public class WorkManageService {

    private final PersonalService personalService;
	@Autowired
	private WorkManageMapper workManageMapper;
	@Autowired UserWorkMapper userWorkMapper;

    WorkManageService(PersonalService personalService) {
        this.personalService = personalService;
    }
	//根据审核状态查询所有列表
	public List<Map<String, String>> queryWorkByState(String workState) {
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.eq("manage_state", workState);
		List<WorkManage> workList=workManageMapper.selectList(qw);
		List<Integer> workIds=new ArrayList<>();
		for(WorkManage work:workList) {
			workIds.add(work.getWorkId());
		}
		if (workIds.isEmpty()) {
	        return new ArrayList<>(); 
	    }
		else {
			QueryWrapper<UserWork> qwu=new QueryWrapper<>();
			qwu.in("work_id", workIds);
			List<UserWork> userWorks=userWorkMapper.selectList(qwu);
			List<Map<String, String>> requestList=new ArrayList<>();
			for(int i=00;i<userWorks.size();i++) {
				 Map<String, String> map=new HashMap<String,String>();
				 UserWork uW=userWorks.get(i);
				 map.put("workId", uW.getWorkId()+"");
				 map.put("workTheme", uW.getWorkTheme());
				 map.put("workReleaseTime",uW.getWorkReleaseTime()+"");
				 map.put("workTotalLike", uW.getWorkTotalLike()+"");
				 map.put("workImage", uW.getWorkImage());
				 map.put("userId",uW.getUserId()+"");
				 requestList.add(map);	 
			}
			return requestList;
		}
	}
	public List<Map<String, String>> queryWorkByResult(String manageResult) {
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.eq("manage_state", "已审核").eq("manage_result", manageResult);
		List<WorkManage> workList=workManageMapper.selectList(qw);
		List<Integer> workIds=new ArrayList<>();
		for(WorkManage work:workList) {
			workIds.add(work.getWorkId());
		}
		if (workIds.isEmpty()) {
	        return new ArrayList<>(); 
	    }
		else {
			QueryWrapper<UserWork> qwu=new QueryWrapper<>();
			qwu.in("work_id", workIds);
			List<UserWork> userWorks=userWorkMapper.selectList(qwu);
			List<Map<String, String>> requestList=new ArrayList<>();
			for(int i=00;i<userWorks.size();i++) {
				 Map<String, String> map=new HashMap<String,String>();
				 UserWork uW=userWorks.get(i);
				 map.put("workId", uW.getWorkId()+"");
				 map.put("workTheme", uW.getWorkTheme());
				 map.put("workReleaseTime",uW.getWorkReleaseTime()+"");
				 map.put("workTotalLike", uW.getWorkTotalLike()+"");
				 map.put("workImage", uW.getWorkImage());
				 map.put("userId",uW.getUserId()+"");
				 requestList.add(map);	 
			}
			return requestList;
		}
	}
	//根据处理时间查询所有动态,返回动态信息和处理信息
	public Page<UserWorkWithManage> queryAllWithManage(int current, int size) {
		Page<WorkManage> page=new Page<>(current,size);
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.orderByDesc("manage_time");
		Page<WorkManage> workPage=workManageMapper.selectPage(page, qw);
		Page<UserWorkWithManage> resultPage=new Page<>(current,size);
		resultPage.setTotal(workPage.getTotal());
		List<UserWorkWithManage> resultList=new ArrayList<>();
		for(WorkManage work:workPage.getRecords()) {
			UserWorkWithManage dto=new UserWorkWithManage();
			dto.setId(work.getId());
			dto.setManageResult(work.getManageResult());
			dto.setManageState(work.getManageState());
			dto.setManageTime(work.getManageTime());
			UserWork  userWork=userWorkMapper.selectById(work.getWorkId());
			dto.setWorkImage(userWork.getWorkImage());
			  dto.setWorkReleaseTime(userWork.getWorkReleaseTime());
			  dto.setWorkTheme(userWork.getWorkTheme());
			  dto.setWorkTotalLike(userWork.getWorkTotalLike());
			  dto.setUserId(userWork.getUserId());
			  resultList.add(dto);
		  }
		resultPage.setRecords(resultList);
		return resultPage;
	}
	//统计作品状态数量
	public int statueCount(String statue) {
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.eq("manage_state",statue);
		List<WorkManage> workList=new ArrayList<>();
		workList=workManageMapper.selectList(qw);
		return workList.size();
	}

	
}
