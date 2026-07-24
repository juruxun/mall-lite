package com.blake.malllite.admin.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blake.malllite.admin.dto.AdminOrderPageDto;
import com.blake.malllite.admin.dto.AdminOrderStatusDto;
import com.blake.malllite.admin.vo.AdminOrderDetailVo;
import com.blake.malllite.admin.vo.AdminOrderVo;

public interface AdminOrderService {
    Page<AdminOrderVo> page(AdminOrderPageDto dto);
    AdminOrderDetailVo getDetail(Long id);
    void updateStatus(AdminOrderStatusDto dto);

}
