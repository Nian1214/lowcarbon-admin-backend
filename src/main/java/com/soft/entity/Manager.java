package com.soft.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("manager")
public class Manager {
	@TableId(type=IdType.AUTO)
	private int managerId;
	private String managerName;
	private String managerPassword;
	private String managerAvatar;
	public String getManagerAvatar() {
		return managerAvatar;
	}
	public void setManagerAvatar(String managerAvatar) {
		this.managerAvatar = managerAvatar;
	}
	public int getManagerId() {
		return managerId;
	}
	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}
	public String getManagerName() {
		return managerName;
	}
	public void setManagerName(String managerName) {
		this.managerName = managerName;
	}
	public String getManagerPassword() {
		return managerPassword;
	}
	public void setManagerPassword(String managerPassword) {
		this.managerPassword = managerPassword;
	}
}
