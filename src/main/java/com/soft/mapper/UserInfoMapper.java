package com.soft.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.soft.entity.UserInfo;


@Mapper

public interface UserInfoMapper extends BaseMapper<UserInfo>{
	 // 统计指定日期注册的用户数量
    @Select("SELECT COUNT(*) FROM user_info WHERE DATE(user_register_time) = #{registerDate}")
    int countUsersByRegisterDate(@Param("registerDate") String registerDate);
}
