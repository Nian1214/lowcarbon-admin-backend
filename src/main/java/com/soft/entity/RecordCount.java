package com.soft.entity;

/**
 * 记录数量返回对象
 */
public class RecordCount {
    private long homeRecordCount;    // 家庭记录数量
    private long travelRecordCount;  // 出行记录数量
    
    public RecordCount(long homeRecordCount, long travelRecordCount) {
        this.homeRecordCount = homeRecordCount;
        this.travelRecordCount = travelRecordCount;
    }
    
    public long getHomeRecordCount() {
        return homeRecordCount;
    }
    
    public void setHomeRecordCount(long homeRecordCount) {
        this.homeRecordCount = homeRecordCount;
    }
    
    public long getTravelRecordCount() {
        return travelRecordCount;
    }
    
    public void setTravelRecordCount(long travelRecordCount) {
        this.travelRecordCount = travelRecordCount;
    }
}