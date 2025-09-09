package com.soft.dto;

public class WorkCommentRequest {
	private int current;
    private int size;
    private WorkCommentSelect select;
	public int getCurrent() {
		return current;
	}
	public void setCurrent(int current) {
		this.current = current;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	public WorkCommentSelect getSelect() {
		return select;
	}
	public void setSelect(WorkCommentSelect select) {
		this.select = select;
	}
    
}
