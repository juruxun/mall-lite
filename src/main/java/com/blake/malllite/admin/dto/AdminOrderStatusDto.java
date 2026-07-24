package com.blake.malllite.admin.dto;

import lombok.Data;



@Data
public class AdminOrderStatusDto {
    private Long id;
    //修改订单后的状态
    private Integer status;

}
