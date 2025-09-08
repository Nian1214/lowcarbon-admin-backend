package com.soft.entity;

import java.sql.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("medal_user_info")
public class MedalUserInfo {
	@TableId(type=IdType.AUTO)
	private int medalUserInfoId;
	private Date medalDate;
	private int userId;
	private int medalId;
	
	public int getMedalUserInfoId() {
		return medalUserInfoId;
	}
	public void setMedalUserInfoId(int medalUserInfoId) {
		this.medalUserInfoId = medalUserInfoId;
	}
	public Date getMedalDate() {
		return medalDate;
	}
	public void setMedalDate(Date medalDate) {
		this.medalDate = medalDate;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getMedalId() {
		return medalId;
	}
	public void setMedalId(int medalId) {
		this.medalId = medalId;
	}
	
	
}
