package com.soft.dto;

public class ViolationRequest {
	 private int current;
     private int size;
     private ViolationQuerySelect select;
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
	 public ViolationQuerySelect getSelect() {
		 return select;
	 }
	 public void setSelect(ViolationQuerySelect select) {
		 this.select = select;
	 }
     
}
