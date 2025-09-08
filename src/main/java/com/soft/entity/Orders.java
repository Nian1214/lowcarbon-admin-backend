package com.soft.entity;

import java.math.BigDecimal;
import java.sql.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import ch.qos.logback.classic.spi.STEUtil;

@TableName("orders")
public class Orders {
	@TableId(type=IdType.AUTO)
	private int ordersId;
	private int goodsId;
	public int getOrdersId() {
		return ordersId;
	}
	public void setOrdersId(int ordersId) {
		this.ordersId = ordersId;
	}
	public int getGoodsId() {
		return goodsId;
	}
	public void setGoodsId(int goodsId) {
		this.goodsId = goodsId;
	}
	public String getGneeAddress() {
		return gneeAddress;
	}
	public void setGneeAddress(String gneeAddress) {
		this.gneeAddress = gneeAddress;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public BigDecimal getCarbonCost() {
		return carbonCost;
	}
	public void setCarbonCost(BigDecimal carbonCost) {
		this.carbonCost = carbonCost;
	}
	public BigDecimal getMoneyCost() {
		return moneyCost;
	}
	public void setMoneyCost(BigDecimal moneyCost) {
		this.moneyCost = moneyCost;
	}
	public String getGneeName() {
		return gneeName;
	}
	public void setGneeName(String gneeName) {
		this.gneeName = gneeName;
	}
	public String getGneePhone() {
		return gneePhone;
	}
	public void setGneePhone(String gneePhone) {
		this.gneePhone = gneePhone;
	}
	public String getOrdersFreight() {
		return ordersFreight;
	}
	public void setOrdersFreight(String ordersFreight) {
		this.ordersFreight = ordersFreight;
	}
	public String getOrdersStatus() {
		return ordersStatus;
	}
	public void setOrdersStatus(String ordersStatus) {
		this.ordersStatus = ordersStatus;
	}
	public Date getOrdersCtime() {
		return ordersCtime;
	}
	public void setOrdersCtime(Date ordersCtime) {
		this.ordersCtime = ordersCtime;
	}
	private String gneeAddress;
	private int userId;
	private BigDecimal carbonCost;
	private BigDecimal moneyCost;
	private String gneeName;
	private String gneePhone;
	private String ordersFreight;
	private String ordersStatus;
	private Date ordersCtime;
	
}
