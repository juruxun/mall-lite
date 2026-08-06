package com.blake.malllite.admin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;



@Data
public class AdminOrderStatusDto {
    @NotNull(message = "id不能为空")
    private Long id;
    //修改订单后的状态
    @NotNull(message = "订单状态不能为空")
    private Integer status;

}
