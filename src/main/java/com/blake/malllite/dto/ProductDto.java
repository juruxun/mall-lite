package com.blake.malllite.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductDto {
    @Schema(description = "商品名称")
    private String name;
    private String description;
    @Schema(description = "商品价格")
    private BigDecimal price;
    private Integer stock;
    private Long categoryId;

}
