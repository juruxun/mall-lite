package com.blake.malllite.admin.vo;

import com.blake.malllite.entity.OrderItem;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class AdminOrderDetailVo {
    private Long id;
    private String orderNo;
    private Long userId;
    private String userName;
    private BigDecimal totalAmount;
    private LocalDateTime createTime;
    private Integer status;

    private List<OrderItem> items;


}
