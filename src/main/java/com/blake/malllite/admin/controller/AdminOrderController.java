package com.blake.malllite.admin.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blake.malllite.admin.dto.AdminOrderPageDto;
import com.blake.malllite.admin.dto.AdminOrderStatusDto;
import com.blake.malllite.admin.service.AdminOrderService;
import com.blake.malllite.admin.vo.AdminOrderDetailVo;
import com.blake.malllite.admin.vo.AdminOrderVo;
import com.blake.malllite.common.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/admin/order")
public class AdminOrderController {
    @Resource
    private AdminOrderService adminOrderService;
    @GetMapping("/list")
    public Result<Page<AdminOrderVo>> list(AdminOrderPageDto dto){
        return Result.success(adminOrderService.page(dto));
    }
    @GetMapping("{/id}")
    public Result<AdminOrderDetailVo> getDetail(@PathVariable Long id){
        return Result.success(adminOrderService.getDetail(id));
    }
    @GetMapping("status")
    public Result<Void> updateStatus(@RequestBody AdminOrderStatusDto dto){
        adminOrderService.updateStatus(dto);
        return Result.success(null);
    }
}
