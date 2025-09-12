package com.soft.service;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;import java.util.stream.Collector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.dto.UserWorkWithManage;
import com.soft.dto.ViolationQuerySelect;
import com.soft.dto.WorkManageSelect;
import com.soft.entity.UserComment;
import com.soft.entity.UserInfo;
import com.soft.entity.UserWork;

import com.soft.entity.WorkManage;
import com.soft.mapper.UserCommentMapper;
import com.soft.mapper.UserInfoMapper;
import com.soft.mapper.UserWorkMapper;
import com.soft.mapper.WorkManageMapper;

@Service
public class WorkManageService {

    private final PersonalService personalService;
	@Autowired
	private WorkManageMapper workManageMapper;
	@Autowired 
	private UserWorkMapper userWorkMapper;
    @Autowired
    private UserCommentMapper userCommentMapper;
    @Autowired
    private UserInfoMapper userInfoMapper;
    WorkManageService(PersonalService personalService) {
        this.personalService = personalService;
    }
//	//根据审核状态查询所有列表
//	public List<Map<String, String>> queryWorkByState(String workState) {
//		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
//		qw.eq("manage_state", workState);
//		List<WorkManage> workList=workManageMapper.selectList(qw);
//		List<Integer> workIds=new ArrayList<>();
//		for(WorkManage work:workList) {
//			workIds.add(work.getWorkId());
//		}
//		if (workIds.isEmpty()) {
//	        return new ArrayList<>(); 
//	    }
//		else {
//			QueryWrapper<UserWork> qwu=new QueryWrapper<>();
//			qwu.in("work_id", workIds);
//			List<UserWork> userWorks=userWorkMapper.selectList(qwu);
//			List<Map<String, String>> requestList=new ArrayList<>();
//			for(int i=00;i<userWorks.size();i++) {
//				 Map<String, String> map=new HashMap<String,String>();
//				 UserWork uW=userWorks.get(i);
//				 map.put("workId", uW.getWorkId()+"");
//				 map.put("workTheme", uW.getWorkTheme());
//				 map.put("workReleaseTime",uW.getWorkReleaseTime()+"");
//				 map.put("workTotalLike", uW.getWorkTotalLike()+"");
//				 map.put("workImage", uW.getWorkImage());
//				 map.put("userId",uW.getUserId()+"");
//				 requestList.add(map);	 
//			}
//			return requestList;
//		}
//	}
//	public List<Map<String, String>> queryWorkByResult(String manageResult) {
//		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
//		qw.eq("manage_state", "已审核").eq("manage_result", manageResult);
//		List<WorkManage> workList=workManageMapper.selectList(qw);
//		List<Integer> workIds=new ArrayList<>();
//		for(WorkManage work:workList) {
//			workIds.add(work.getWorkId());
//		}
//		if (workIds.isEmpty()) {
//	        return new ArrayList<>(); 
//	    }
//		else {
//			QueryWrapper<UserWork> qwu=new QueryWrapper<>();
//			qwu.in("work_id", workIds);
//			List<UserWork> userWorks=userWorkMapper.selectList(qwu);
//			List<Map<String, String>> requestList=new ArrayList<>();
//			for(int i=00;i<userWorks.size();i++) {
//				 Map<String, String> map=new HashMap<String,String>();
//				 UserWork uW=userWorks.get(i);
//				 map.put("workId", uW.getWorkId()+"");
//				 map.put("workTheme", uW.getWorkTheme());
//				 map.put("workReleaseTime",uW.getWorkReleaseTime()+"");
//				 map.put("workTotalLike", uW.getWorkTotalLike()+"");
//				 map.put("workImage", uW.getWorkImage());
//				 map.put("userId",uW.getUserId()+"");
//				 requestList.add(map);	 
//			}
//			return requestList;
//		}
//	}
	//根据处理时间查询所有动态,返回动态信息和处理信息
	public Page<UserWorkWithManage> queryAllWithManage(int current, int size,ViolationQuerySelect select) {
		Page<WorkManage> page=new Page<>(current,size);
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.orderByDesc("manage_time").eq("manage_result", "驳回");
		//选择了时间
		if(select.getSelectDate()!=null&&!select.getSelectDate().isEmpty()) {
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
		            qw.ge("manage_time", Timestamp.valueOf(startTime)); // 大于等于开始时间
		            qw.le("manage_time", Timestamp.valueOf(endTime));   // 小于等于结束时间
		        }	 
		} 
		//如果选择了驳回原因
		if(select.getViolationReson()!=null&&!select.getViolationReson().isEmpty()) {  	
	    		qw.eq("manage_reson",select.getViolationReson());
	    }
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
			dto.setManageReson(work.getManageReson());
			UserWork  userWork=userWorkMapper.selectById(work.getWorkId());
			dto.setWorkImage(userWork.getWorkImage());
			 dto.setWorkReleaseTime(userWork.getWorkReleaseTime());
			  dto.setWorkTheme(userWork.getWorkTheme());
			  dto.setWorkTotalLike(userWork.getWorkTotalLike());
			  dto.setUserId(userWork.getUserId());
			  UserInfo userInfo=userInfoMapper.selectById(userWork.getUserId());
			  dto.setUserPhone(userInfo.getUserPhone());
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
	//统计违规内容（较昨日减少）
	public Long errorWork() {
		LocalDateTime now = LocalDateTime.now();
		QueryWrapper<WorkManage> qw=new QueryWrapper<>();
		qw.eq("manage_time", now).eq("manage_result","驳回");
		long count=workManageMapper.selectCount(qw);
		return count;
	}
	//修改审核结果
	public  int updateManageResult(WorkManage workManage) {	
		if("未审核".equals(workManage.getManageState())) {
			long currentTimeMillis = System.currentTimeMillis();
			workManage.setManageState("已审核");
			workManage.setManageTime(new Date(currentTimeMillis));
			return workManageMapper.updateById(workManage);
		}
		else {
			return workManageMapper.updateById(workManage);
		}
		
	}
	//根据id查询当前动态的审核情况
	public WorkManage queryOne(int id) {	
		return workManageMapper.selectById(id);
	}
	//批量通过
	public int delSelect(List<WorkManage> works) {
		// TODO Auto-generated method stub
		return 0;
	}
	//删除评论
	public int DelComment(UserComment comment) {
		if(comment.getCommentStatus()==0||comment.getCommentStatus()==1) {
			comment.setCommentStatus(-1);
			long currentTimeMillis = System.currentTimeMillis();
			comment.setCommentDate(new Date(currentTimeMillis));
		}
		return userCommentMapper.updateById(comment);
	}
    //查询一个评论
	public UserComment queryOneComment(int id) {
		return userCommentMapper.selectById(id);
	}
	
	
}
