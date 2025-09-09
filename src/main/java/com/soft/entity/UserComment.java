package com.soft.entity;

import java.sql.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("user_comments")
public class UserComment {
	@TableId(type=IdType.AUTO)
	private int commentId;
	private int commentUserId;
	private int beCommentedUserId;
	private int beCommentedWorkId;
	private String commentContent;
	private Date commentDate;
	private int commentStatus;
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
	
}
