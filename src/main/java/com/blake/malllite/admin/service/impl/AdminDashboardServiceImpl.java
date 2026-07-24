package com.blake.malllite.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.blake.malllite.admin.dto.DashboardVo;
import com.blake.malllite.admin.service.AdminDashboardService;
import com.blake.malllite.entity.Order;
import com.blake.malllite.mapper.OrderMapper;
import com.blake.malllite.mapper.ProductMapper;
import com.blake.malllite.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {
    @Resource
    private ProductMapper productMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private OrderMapper orderMapper;
    @Override
    public DashboardVo getDashboard() {
        //商品数量统计
        Long productCount = productMapper.selectCount(null);
        //用户数量统计
        Long userCount= userMapper.selectCount(null);
        //订单数量统计
        Long orderCount = orderMapper.selectCount(null);
        //待处理订单统计(状态为0)
        LambdaQueryWrapper<Order> wrapper =new LambdaQueryWrapper<>();
        wrapper.eq(Order::getStatus,0);
        Long pendingOrder=orderMapper.selectCount(wrapper);

        //销售额统计
        QueryWrapper<Order>  totalWrapper =new QueryWrapper<>();
        totalWrapper.select("sum (total_amount) as total ").eq("status",1);
        Map<String,Object> map =
                orderMapper.selectMaps(wrapper)
                        .get(0);

        BigDecimal total=map.get("total")==null?BigDecimal.ZERO:
                new BigDecimal(map.get("total").toString());

        DashboardVo vo =new DashboardVo();
        vo.setProductCount(productCount);
        vo.setUserCount(userCount);
        vo.setOrderCount(orderCount);
        vo.setPendingOrder(pendingOrder);
        vo.setSalesAmount(total);
        return vo;







    }
}
