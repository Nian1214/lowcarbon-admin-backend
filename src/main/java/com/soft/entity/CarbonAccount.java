package com.soft.entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
@TableName("carbon_account")
public class CarbonAccount {
    // 碳账户唯一标识 
	@TableId(type=IdType.AUTO)
    private int carbonAccountId;
    // 用户唯一标识（关联用户信息）
    private int userId;
    // 总获得积分 
    private BigDecimal totalCarbonEmission;
    // 拥有积分 
    private BigDecimal carbonReduction;
    // 出行记录唯一标识（关联出行记录）
    private int travelId;
    // 家庭行为记录唯一标识（关联家庭行为记录）
    private int homeActionId;
    // 订单唯一标识（关联订单信息）
    private int ordersId;
    // 最后更新时间 
    private LocalDateTime lastUpdateTime;

	public int getCarbonAccountId() {
		return carbonAccountId;
	}
	public void setCarbonAccountId(int carbonAccountId) {
		this.carbonAccountId = carbonAccountId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public BigDecimal getTotalCarbonEmission() {
		return totalCarbonEmission;
	}
	public void setTotalCarbonEmission(BigDecimal totalCarbonEmission) {
		this.totalCarbonEmission = totalCarbonEmission;
	}
	public BigDecimal getCarbonReduction() {
		return carbonReduction;
	}
	public void setCarbonReduction(BigDecimal carbonReduction) {
		this.carbonReduction = carbonReduction;
	}
	public int getTravelId() {
		return travelId;
	}
	public void setTravelId(int travelId) {
		this.travelId = travelId;
	}
	public int getHomeActionId() {
		return homeActionId;
	}
	public void setHomeActionId(int homeActionId) {
		this.homeActionId = homeActionId;
	}

	public LocalDateTime getLastUpdateTime() {
		return lastUpdateTime;
	}
	public void setLastUpdateTime(LocalDateTime lastUpdateTime) {
		this.lastUpdateTime = lastUpdateTime;
	}
	public int getOrdersId() {
		return ordersId;
	}
	public void setOrdersId(int ordersId) {
		this.ordersId = ordersId;
	}
	
}