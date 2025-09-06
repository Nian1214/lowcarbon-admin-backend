package com.soft.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("goods")
public class Goods {
	@TableId(type=IdType.AUTO)
	private int goodsId;
	private String goodsName;
    private String goodsDetails;
    private BigDecimal carbonPrice;
    private BigDecimal moneyPrice;
    private String goodsType;
    private String goodsImage;
    private String goodsStatus;
    private String goodsStock;
	public int getGoodsId() {
		return goodsId;
	}
	public void setGoodsId(int goodsId) {
		this.goodsId = goodsId;
	}
	public String getGoodsName() {
		return goodsName;
	}
	public void setGoodsName(String goodsName) {
		this.goodsName = goodsName;
	}
	public String getGoodsDetails() {
		return goodsDetails;
	}
	public void setGoodsDetails(String goodsDetails) {
		this.goodsDetails = goodsDetails;
	}
	public BigDecimal getCarbonPrice() {
		return carbonPrice;
	}
	public void setCarbonPrice(BigDecimal carbonPrice) {
		this.carbonPrice = carbonPrice;
	}
	public BigDecimal getMoneyPrice() {
		return moneyPrice;
	}
	public void setMoneyPrice(BigDecimal moneyPrice) {
		this.moneyPrice = moneyPrice;
	}
	public String getGoodsType() {
		return goodsType;
	}
	public void setGoodsType(String goodsType) {
		this.goodsType = goodsType;
	}
	public String getGoodsImage() {
		return goodsImage;
	}
	public void setGoodsImage(String goodsImage) {
		this.goodsImage = goodsImage;
	}
	public String getGoodsStatus() {
		return goodsStatus;
	}
	public void setGoodsStatus(String goodsStatus) {
		this.goodsStatus = goodsStatus;
	}
	public String getGoodsStock() {
		return goodsStock;
	}
	public void setGoodsStack(String goodsStock) {
		this.goodsStock = goodsStock;
	}
}
