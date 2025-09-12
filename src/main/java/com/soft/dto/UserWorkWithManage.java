package com.soft.dto;

import java.sql.Date;

public class UserWorkWithManage {
	private int workId;
	//作品主题
   private String workTheme;
   //作品发布时间
   private Date workReleaseTime;
   //作品总点赞数
   private int workTotalLike;
   //作品图片信息
   private String workImage;
   //用户Id
   private int userId;
   private int  id;
	private String manageState;
	private String manageResult;
	private Date manageTime;
	private String manageReson;
	private String userPhone;
	
	public String getUserPhone() {
		return userPhone;
	}
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}
	public String getManageReson() {
		return manageReson;
	}
	public void setManageReson(String manageReson) {
		this.manageReson = manageReson;
	}
	public int getWorkId() {
		return workId;
	}
	public void setWorkId(int workId) {
		this.workId = workId;
	}
	public String getWorkTheme() {
		return workTheme;
	}
	public void setWorkTheme(String workTheme) {
		this.workTheme = workTheme;
	}
	public Date getWorkReleaseTime() {
		return workReleaseTime;
	}
	public void setWorkReleaseTime(Date workReleaseTime) {
		this.workReleaseTime = workReleaseTime;
	}
	public int getWorkTotalLike() {
		return workTotalLike;
	}
	public void setWorkTotalLike(int workTotalLike) {
		this.workTotalLike = workTotalLike;
	}
	public String getWorkImage() {
		return workImage;
	}
	public void setWorkImage(String workImage) {
		this.workImage = workImage;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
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
