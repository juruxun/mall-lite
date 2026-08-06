package com.blake.malllite.admin.dto;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductAdminUpdateDto {
    @NotBlank(message = "商品id不能为空")
    private  Long id;
    @NotBlank(message="商品名称不能为空")
    private  String name;
    @NotBlank(message = "分类不能为空")
    private Long categoryId;

    @NotNull(message = "价格不为空")
    @DecimalMin(value = "0",message = "价格不能小于0")
    private BigDecimal price;

    @NotNull(message = "库存不能为空")
    @Min(value = 0,message = "库存不能小于0")
    private Integer stock;

    private String description;




}
