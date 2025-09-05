package com.soft.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("user_info")
public class UserInfo {
	@TableId(type=IdType.AUTO)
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
public String getUserStatus() {
	return userStatus;
}

  public LocalDateTime getUserRegisterTime() {
	return userRegisterTime;
}

public void setUserRegisterTime(LocalDateTime userRegisterTime) {
	this.userRegisterTime = userRegisterTime;
}

  public void setUserStatus(String userStatus) {
	this.userStatus = userStatus;
  }

  public String getUserRemark() {
	return userRemark;
  }

  public void setUserRemark(String userRemark) {
	this.userRemark= userRemark;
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
}
