package com.soft.entity;

import java.sql.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
@TableName("user_work")
public class UserWork {
	@TableId(type=IdType.AUTO)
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
   public int getUserId() {
	return userId;
}

   public void setUserId(int userId) {
	this.userId = userId;
   }

   public String getWorkImage() {
	return workImage;
}

   public void setWorkImage(String workImage) {
	this.workImage = workImage;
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
}
