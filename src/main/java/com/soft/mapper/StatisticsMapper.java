package com.soft.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface StatisticsMapper extends BaseMapper {
    List<Map<String, Object>> selectUserGrowthTrend(@Param("timeRange") String timeRange);
}