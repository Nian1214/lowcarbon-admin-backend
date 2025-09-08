package com.soft.entity;

import java.sql.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("work_manager")
public class WorkManage {
	@TableId(type=IdType.AUTO)
	private int  id;
	private int workId;
	private String manageState;
	private String manageResult;
	private Date manageTime;
	private String manageReson;
	public String getManageReson() {
		return manageReson;
	}
	public void setManageReson(String manageReson) {
		this.manageReson = manageReson;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getWorkId() {
		return workId;
	}
	public void setWorkId(int workId) {
		this.workId = workId;
	}
	public String getManageState() {
		return manageState;
	}
	public void setManageState(String manageState) {
		this.manageState = manageState;
	}
	public String getManageResult() {
		return manageResult;
	}
	public void setManageResult(String manageResult) {
		this.manageResult = manageResult;
	}
	public Date getManageTime() {
		return manageTime;
	}
	public void setManageTime(Date manageTime) {
		this.manageTime = manageTime;
	}
	
	
}
