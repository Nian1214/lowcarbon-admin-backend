package com.soft.service;

import java.util.List;
import java.util.Map;

public interface StatisticsService {
    List<Map<String, Object>> getUserGrowthTrend(String timeRange);
    
    Map<String, Object> getUserGrowthComparison();
}