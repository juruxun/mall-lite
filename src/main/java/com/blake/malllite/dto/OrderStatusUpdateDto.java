package com.blake.malllite.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderStatusUpdateDto {
    private Long id;
    @Schema(description = "订单状态")
    private Integer status;
}
