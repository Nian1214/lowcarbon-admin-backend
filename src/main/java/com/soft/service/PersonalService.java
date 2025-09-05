package com.soft.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
