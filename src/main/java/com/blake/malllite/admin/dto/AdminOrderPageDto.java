package com.blake.malllite.admin.dto;

import lombok.Data;

//对后台订单进行分页管理,支持查询订单编号和订单状态
@Data
public class AdminOrderPageDto {
    private Integer page=1;
    private Integer size=10;
    private Integer status;
    private String orderNo;



}
