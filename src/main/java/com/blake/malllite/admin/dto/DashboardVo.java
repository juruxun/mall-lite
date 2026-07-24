package com.blake.malllite.admin.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
//后台数据统计模块
public class DashboardVo {
    //商品数量
    private Long productCount;
    //用户数量
    private Long userCount;
    //订单数量
    private Long orderCount;
    //销售额
    private BigDecimal salesAmount;
    //待处理订单
    private Long pendingOrder;


}
