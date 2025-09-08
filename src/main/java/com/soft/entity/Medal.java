package com.soft.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("medal")
public class Medal {
	@TableId(type=IdType.AUTO)
	private int medalId;
	private String medalName;
	private String medalRules;
	private String medalImg;
	private int medalState;
	private int medalAborn;
	public int getMedalAborn() {
		return medalAborn;
	}
	public void setMedalAborn(int medalAborn) {
		this.medalAborn = medalAborn;
	}
	public int getMedalState() {
		return medalState;
	}
	public void setMedalState(int medalState) {
		this.medalState = medalState;
	}
	public String getMedalImg() {
		return medalImg;
	}
	public void setMedalImg(String medalImg) {
		this.medalImg = medalImg;
	}
	public int getMedalId() {
		return medalId;
	}
	public void setMedalId(int medalId) {
		this.medalId = medalId;
	}
	public String getMedalName() {
		return medalName;
	}
	public void setMedalName(String medalName) {
		this.medalName = medalName;
	}
	public String getMedalRules() {
		return medalRules;
	}
	public void setMedalRules(String medalRules) {
		this.medalRules = medalRules;
	}
	

}
