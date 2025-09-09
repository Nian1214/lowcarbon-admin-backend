package com.soft.dto;

import java.sql.Date;

public class workCommentWithInfo {
	private int commentId;
	private int commentUserId;
	private int beCommentedUserId;
	private int beCommentedWorkId;
	private String commentContent;
	private Date commentDate;
	private int commentStatus;
	private int commentuserId;
	private String commentuserName;
	private String commentuserPhone;
	private String commentuserStatus;
	private String beCommentuserName;
	private String beCommentuserPhone;
	private int workId;
	private String workTheme;
	private String workImage;
	public int getCommentuserId() {
		return commentuserId;
	}
	public void setCommentuserId(int commentuserId) {
		this.commentuserId = commentuserId;
	}
	public String getCommentuserName() {
		return commentuserName;
	}
	public void setCommentuserName(String commentuserName) {
		this.commentuserName = commentuserName;
	}
	public String getCommentuserPhone() {
		return commentuserPhone;
	}
	public void setCommentuserPhone(String commentuserPhone) {
		this.commentuserPhone = commentuserPhone;
	}
	public String getCommentuserStatus() {
		return commentuserStatus;
	}
	public void setCommentuserStatus(String commentuserStatus) {
		this.commentuserStatus = commentuserStatus;
	}
	public String getBeCommentuserName() {
		return beCommentuserName;
	}
	public void setBeCommentuserName(String beCommentuserName) {
		this.beCommentuserName = beCommentuserName;
	}
	public String getBeCommentuserPhone() {
		return beCommentuserPhone;
	}
	public void setBeCommentuserPhone(String beCommentuserPhone) {
		this.beCommentuserPhone = beCommentuserPhone;
	}
	
	 
	 public int getCommentStatus() {
		return commentStatus;
	}
	 public void setCommentStatus(int commentStatus) {
		 this.commentStatus = commentStatus;
	 }
	 public int getCommentId() {
		 return commentId;
	 }
	 public void setCommentId(int commentId) {
		 this.commentId = commentId;
	 }
	 public int getCommentUserId() {
		 return commentUserId;
	 }
	 public void setCommentUserId(int commentUserId) {
		 this.commentUserId = commentUserId;
	 }
	 public int getBeCommentedUserId() {
		 return beCommentedUserId;
	 }
	 public void setBeCommentedUserId(int beCommentedUserId) {
		 this.beCommentedUserId = beCommentedUserId;
	 }
	 public int getBeCommentedWorkId() {
		 return beCommentedWorkId;
	 }
	 public void setBeCommentedWorkId(int beCommentedWorkId) {
		 this.beCommentedWorkId = beCommentedWorkId;
	 }
	 public String getCommentContent() {
		 return commentContent;
	 }
	 public void setCommentContent(String commentContent) {
		 this.commentContent = commentContent;
	 }
	 public Date getCommentDate() {
		 return commentDate;
	 }
	 public void setCommentDate(Date commentDate) {
		 this.commentDate = commentDate;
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
	 public String getWorkImage() {
		 return workImage;
	 }
	 public void setWorkImage(String workImage) {
		 this.workImage = workImage;
	 }
	 
}
