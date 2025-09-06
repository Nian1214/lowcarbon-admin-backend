package com.soft.service;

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
}