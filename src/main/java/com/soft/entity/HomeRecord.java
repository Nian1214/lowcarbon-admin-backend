package com.soft.entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
@TableName("home_record")
public class HomeRecord {
    // 家庭行为记录唯一标识 
	@TableId(type=IdType.AUTO)
    private int homeActionId;
    // 家庭行为名称（如垃圾分类、节能电器使用等）
    private String homeActionName;
    // 家庭行为数量 
    private BigDecimal homeActionQuantity;
    // 家庭行为获得积分 
    private int homeEarnedPoints;
    // 家庭行为日期 
    private Date homeDate;
    // 家庭行为时间 
    private Time homeTime;
    // 家庭行为碳减排量 
    private BigDecimal homeCarbonReduction;
    //加入userId
    private int userId;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getHomeActionId() {
		return homeActionId;
	}
	public void setHomeActionId(int homeActionId) {
		this.homeActionId = homeActionId;
	}
	public String getHomeActionName() {
		return homeActionName;
	}
	public void setHomeActionName(String homeActionName) {
		this.homeActionName = homeActionName;
	}
	public BigDecimal getHomeActionQuantity() {
		return homeActionQuantity;
	}
	public void setHomeActionQuantity(BigDecimal homeActionQuantity) {
		this.homeActionQuantity = homeActionQuantity;
	}
	public int getHomeEarnedPoints() {
		return homeEarnedPoints;
	}
	public void setHomeEarnedPoints(int homeEarnedPoints) {
		this.homeEarnedPoints = homeEarnedPoints;
	}
	public Date getHomeDate() {
		return homeDate;
	}
	public void setHomeDate(Date homeDate) {
		this.homeDate = homeDate;
	}
	public Time getHomeTime() {
		return homeTime;
	}
	public void setHomeTime(Time homeTime) {
		this.homeTime = homeTime;
	}
	public BigDecimal getHomeCarbonReduction() {
		return homeCarbonReduction;
	}
	public void setHomeCarbonReduction(BigDecimal homeCarbonReduction) {
		this.homeCarbonReduction = homeCarbonReduction;
	}
    
}