package com.soft.dto;

public class WorkManageRequest {
     private int current;
     private int size;
     private WorkManageSelect select;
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
	 public WorkManageSelect getSelect() {
		 return select;
	 }
	 public void setSelect(WorkManageSelect select) {
		 this.select = select;
	 }
     
}
