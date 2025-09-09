package com.soft.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.soft.entity.Manager;
import com.soft.mapper.ManagerMapper;

@Service
public class IndexService {
	@Autowired
	private ManagerMapper managerMapper;
	
	// 管理员登录
    public Map<String, String> managerLogin(String managerName, String managerPassword) {
        QueryWrapper<Manager> uw = new QueryWrapper<>();
        uw.eq("manager_name", managerName);
        uw.eq("manager_password", managerPassword);
        uw.eq("manager_avatar", "正常");
        List<Manager> managerList = managerMapper.selectList(uw);
        Map<String, String> map = new HashMap<>();
        
        if (managerList != null && managerList.size() == 1) {
            Manager manager = managerList.get(0);
            Integer managerId=managerList.get(0).getManagerId();
            map.put("managerId", managerId+"");
            map.put("managerName", manager.getManagerName());
            map.put("managerAvatar", manager.getManagerAvatar());
            map.put("loginState", "success");
            map.put("message", "管理员登录成功");
        } else {
            map.put("loginState", "error");
            map.put("message", "管理员账号或密码错误/该管理员已被禁用");
        }
        return map;
    }
}
