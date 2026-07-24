package com.blake.malllite.admin.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//Admin订单管理模块，admin在后台需要看到所有的用户和用户的订单
@Data
public class AdminOrderVo {
    private Long id;//订单id
    private String orderNo;//订单编号
    private Long userId;//用户Id
    private BigDecimal totalAmount; //订单价格
    private Integer status; //订单状态
    private LocalDateTime createTime;


}
