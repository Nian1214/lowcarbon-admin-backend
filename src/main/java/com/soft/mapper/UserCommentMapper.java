package com.soft.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.soft.entity.UserComment;

@Mapper
public interface UserCommentMapper extends BaseMapper<UserComment> {

}
