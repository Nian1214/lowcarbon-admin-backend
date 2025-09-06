package com.soft.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soft.service.StatisticsService;

@RestController
@RequestMapping("/Statistics")
@CrossOrigin
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @RequestMapping("/userGrowthTrend")
    public Object getUserGrowthTrend(@RequestParam String timeRange) {
        return statisticsService.getUserGrowthTrend(timeRange);
    }
    
    @RequestMapping("/userGrowthComparison")
    public Object getUserGrowthComparison() {
        return statisticsService.getUserGrowthComparison();
    }
}