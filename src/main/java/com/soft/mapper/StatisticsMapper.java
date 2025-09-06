package com.soft.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface StatisticsMapper extends BaseMapper {
    List<Map<String, Object>> selectUserGrowthTrend(@Param("timeRange") String timeRange);
    
    Integer selectUserCountByWeek(@Param("weekOffset") Integer weekOffset);
    
    Integer selectUserCountByMonth(@Param("monthOffset") Integer monthOffset);
    
    Integer selectUserCountByYear(@Param("yearOffset") Integer yearOffset);
}