package com.soft.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soft.entity.RecordCount;
import com.soft.service.UserInfoQueryService;

@CrossOrigin
@RestController
@RequestMapping("/UserInfoQuery")
public class UserInfoQueryController {
      @Autowired
      private UserInfoQueryService userinfoqueryservice;
      
      @RequestMapping("/query")
      public long queryrecords() {
    	  long num= userinfoqueryservice.queryrecords();
    	 return num;
      }
      
      /**
       * 根据时间范围查询家庭记录和出行记录数量
       * @param timeRange 时间范围：week（本周）、month（本月）、year（本年）
       * @return 包含家庭记录和出行记录数量的对象
       */
      @RequestMapping("/queryByTimeRange")
      public RecordCount queryByTimeRange(@RequestParam("timeRange") String timeRange) {
    	  return userinfoqueryservice.queryRecordsByTimeRange(timeRange);
      }
}
