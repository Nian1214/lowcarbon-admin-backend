package com.soft.dto;

import java.sql.Date;
import java.time.LocalDateTime;

public class UserWorkWithInfo {
	private int id;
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
   
   private String userName;
   private String userPassword;
   //用户地址
   private String userAddress;
   //用户手机号码
   private String userPhone;
   //用户头像信息
   private String userAvatar;
   //用户状态
   private String userStatus;
   //用户备注
   private String userRemark;
   // 最后更新时间 
   private LocalDateTime userRegisterTime;
   //作品审核状态
   private String manageState;
   //作品审核结果
   private String manageResult;
   public int getId() {
	return id;
}
   public void setId(int id) {
	this.id = id;
   }
   public String getManageResult() {
	return manageResult;
}
   public void setManageResult(String manageResult) {
	this.manageResult = manageResult;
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
   public String getUserName() {
	return userName;
   }
   public void setUserName(String userName) {
	this.userName = userName;
   }
   public String getUserPassword() {
	return userPassword;
   }
   public void setUserPassword(String userPassword) {
	this.userPassword = userPassword;
   }
   public String getUserAddress() {
	return userAddress;
   }
   public void setUserAddress(String userAddress) {
	this.userAddress = userAddress;
   }
   public String getUserPhone() {
	return userPhone;
   }
   public void setUserPhone(String userPhone) {
	this.userPhone = userPhone;
   }
   public String getUserAvatar() {
	return userAvatar;
   }
   public void setUserAvatar(String userAvatar) {
	this.userAvatar = userAvatar;
   }
   public String getUserStatus() {
	return userStatus;
   }
   public void setUserStatus(String userStatus) {
	this.userStatus = userStatus;
   }
   public String getUserRemark() {
	return userRemark;
   }
   public void setUserRemark(String userRemark) {
	this.userRemark = userRemark;
   }
   public LocalDateTime getUserRegisterTime() {
	return userRegisterTime;
   }
   public void setUserRegisterTime(LocalDateTime userRegisterTime) {
	this.userRegisterTime = userRegisterTime;
   }
   public String getManageState() {
	return manageState;
   }
   public void setManageState(String manageState) {
	this.manageState = manageState;
   }
   
}
