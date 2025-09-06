package com.soft.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soft.service.UserInfoQueryService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/UserInfoQuery")
public class UserInfoQueryController {
      @Autowired
      private UserInfoQueryService userinfoqueryservice;
    
      @RequestMapping("/queryByTimeRange")
      public Map<String,Long> queryByTimeRange(String timeRange) {
    	  return userinfoqueryservice.queryRecordsByTimeRange(timeRange);
      }
}
