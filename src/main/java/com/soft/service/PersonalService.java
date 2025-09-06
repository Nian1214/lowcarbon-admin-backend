package com.soft.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.soft.entity.UserInfo;
import com.soft.mapper.UserInfoMapper;

@Service
public class PersonalService {
	@Autowired
	private UserInfoMapper userInfoMapper;
	public Page<UserInfo> listPage(int current,int size){
    	Page<UserInfo>page=new Page<>(current,size);
    	return userInfoMapper.selectPage(page, null);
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
}
