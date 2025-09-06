package com.soft.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft.mapper.StatisticsMapper;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private StatisticsMapper statisticsMapper;

    @Override
    public List<Map<String, Object>> getUserGrowthTrend(String timeRange) {
        return statisticsMapper.selectUserGrowthTrend(timeRange);
    }

    @Override
    public Map<String, Object> getUserGrowthComparison() {
        Map<String, Object> result = new HashMap<>();
        
        // 获取本周和上周数据
        result.put("thisWeek", statisticsMapper.selectUserCountByWeek(0));
        result.put("lastWeek", statisticsMapper.selectUserCountByWeek(1));
        
        // 获取本月和上月数据
        result.put("thisMonth", statisticsMapper.selectUserCountByMonth(0));
        result.put("lastMonth", statisticsMapper.selectUserCountByMonth(1));
        
        // 获取本年和上一年数据
        result.put("thisYear", statisticsMapper.selectUserCountByYear(0));
        result.put("lastYear", statisticsMapper.selectUserCountByYear(1));
        
        return result;
    }
}