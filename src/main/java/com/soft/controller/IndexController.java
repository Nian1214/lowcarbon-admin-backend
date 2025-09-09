package com.soft.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.soft.service.IndexService;

@CrossOrigin
@RestController
@RequestMapping("/Index")
public class IndexController {
	@Autowired
	private IndexService indexService;
	@RequestMapping("/managerlogin")
    public Map<String, String> managerLogin(@RequestBody Map<String, String> managerInfo) {
        String managerName = managerInfo.get("managerName");
        String managerPassword = managerInfo.get("managerPassword");
        return indexService.managerLogin(managerName, managerPassword);
    }
}
