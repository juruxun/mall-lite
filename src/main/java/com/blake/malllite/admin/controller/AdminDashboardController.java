package com.blake.malllite.admin.controller;

import com.blake.malllite.admin.dto.DashboardVo;
import com.blake.malllite.admin.service.AdminDashboardService;
import com.blake.malllite.common.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/dashboard")
public class AdminDashboardController  {
    @Resource
    private AdminDashboardService adminDashboardService;
    @GetMapping
    public Result<DashboardVo> getDashBoard(){
        return Result.success(adminDashboardService.getDashboard());
    }


}
