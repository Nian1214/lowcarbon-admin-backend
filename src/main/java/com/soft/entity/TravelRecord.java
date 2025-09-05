package com.soft.entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
@TableName("travel_record")
public class TravelRecord {
    // 出行记录唯一标识 
	@TableId(type=IdType.AUTO)
    private int travelId;
    // 出行方式（如步行、骑行等）
    private String travelMode;
    // 出行日期 
    private Date travelDate;
    // 出行时间 
    private Time travelTime;
    // 出行距离 
    private BigDecimal travelDistance;
    // 出行起点 
    private String travelStartPoint;
    // 出行终点 
    private String travelEndPoint;
    // 出行备注 
    private String travelRemark;
	// 出行获得积分 
    private int travelEarnedPoints;
    // 出行碳减排量 
    private BigDecimal travelCarbonReduction;
    private int userId;
    public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getTravelId() {
		return travelId;
	}
	public void setTravelId(int travelId) {
		this.travelId = travelId;
	}
	public String getTravelMode() {
		return travelMode;
	}
	public void setTravelMode(String travelMode) {
		this.travelMode = travelMode;
	}
	public Date getTravelDate() {
		return travelDate;
	}
	public void setTravelDate(Date travelDate) {
		this.travelDate = travelDate;
	}
	public Time getTravelTime() {
		return travelTime;
	}
	public void setTravelTime(Time travelTime) {
		this.travelTime = travelTime;
	}
	public BigDecimal getTravelDistance() {
		return travelDistance;
	}
	public void setTravelDistance(BigDecimal travelDistance) {
		this.travelDistance = travelDistance;
	}
	public String getTravelStartPoint() {
		return travelStartPoint;
	}
	public void setTravelStartPoint(String travelStartPoint) {
		this.travelStartPoint = travelStartPoint;
	}
	public String getTravelEndPoint() {
		return travelEndPoint;
	}
	public void setTravelEndPoint(String travelEndPoint) {
		this.travelEndPoint = travelEndPoint;
	}
	public String getTravelRemark() {
		return travelRemark;
	}
	public void setTravelRemark(String travelRemark) {
		this.travelRemark = travelRemark;
	}
	public int getTravelEarnedPoints() {
		return travelEarnedPoints;
	}
	public void setTravelEarnedPoints(int travelEarnedPoints) {
		this.travelEarnedPoints = travelEarnedPoints;
	}
	public BigDecimal getTravelCarbonReduction() {
		return travelCarbonReduction;
	}
	public void setTravelCarbonReduction(BigDecimal travelCarbonReduction) {
		this.travelCarbonReduction = travelCarbonReduction;
	}


}
