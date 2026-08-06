package com.blake.malllite.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.blake.malllite.admin.dto.AdminOrderPageDto;
import com.blake.malllite.admin.dto.AdminOrderStatusDto;
import com.blake.malllite.admin.service.AdminOrderService;
import com.blake.malllite.admin.vo.AdminOrderDetailVo;
import com.blake.malllite.admin.vo.AdminOrderVo;
import com.blake.malllite.common.excetion.BusinessException;
import com.blake.malllite.entity.Order;
import com.blake.malllite.entity.OrderItem;
import com.blake.malllite.entity.User;
import com.blake.malllite.mapper.OrderItemMapper;
import com.blake.malllite.mapper.OrderMapper;
import com.blake.malllite.mapper.UserMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.javassist.compiler.ast.NewExpr;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
@Slf4j
@Service
public class AdminOrderServiceImpl implements AdminOrderService {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private OrderItemMapper orderItemMapper;
    @Resource
    private UserMapper userMapper;

    @Override
    public Page<AdminOrderVo> page(AdminOrderPageDto dto) {
        Page<Order> page =new Page<>(dto.getPage(),dto.getSize());
        LambdaQueryWrapper<Order> wrapper =new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(dto.getOrderNo()),Order::getOrderNo,dto.getOrderNo());
        wrapper.eq(dto.getStatus()!=null,Order::getStatus,dto.getStatus());
        Page<Order> result =  orderMapper.selectPage(page,wrapper);
        Page<AdminOrderVo> voPage =new Page<>();
        voPage.setPages(result.getPages());
        voPage.setCurrent(result.getCurrent());
        voPage.setSize(result.getSize());
        voPage.setTotal(result.getTotal());
        List<AdminOrderVo> voList =result.getRecords().stream().map(
                order -> {
                    AdminOrderVo vo =new AdminOrderVo();
                    BeanUtils.copyProperties(order,vo);
                    return vo;
                }).toList();
        voPage.setRecords(voList);
        return voPage;


    }

    @Override
    public AdminOrderDetailVo getDetail(Long id) {
        //查询订单
        Order order = orderMapper.selectById(id);
        if (order==null){
            throw new BusinessException("该订单不存在");
        }
        //查询订单的商品详情OrderItem
        LambdaQueryWrapper<OrderItem> wrapper =new LambdaQueryWrapper<>();
        wrapper.eq(OrderItem::getOrderId,id);
        List<OrderItem> items = orderItemMapper.selectList(wrapper);

        //4.封装vo
        AdminOrderDetailVo vo = new AdminOrderDetailVo();
        BeanUtils.copyProperties(order,vo);

        //查询用户，并获取用户名，将用户名封装给vo
        User user = userMapper.selectById(order.getUserId());
        if (user!=null){
            vo.setUserName(user.getUsername());
        }
        vo.setItems(items);

        return vo;
    }

    @Override
    public void updateStatus(AdminOrderStatusDto dto) {
        Order order = orderMapper.selectById(dto.getId());
        if (order==null){
            throw new BusinessException("订单不存在");
        }

        //订单状态合法性检查
        Integer status = order.getStatus();
        if (status!=0&&status!=1&&status!=2&&status!=3){
            throw new BusinessException("当前订单状态非法无法修改");
        }
        //订单状态校验(这里开始扩充订单状态: 0:未支付，1：已支付，2：已取消，3：已完成)
        Integer oldStatus = order.getStatus();
        if (oldStatus==2){
            throw new BusinessException("已取消订单不能修改");
        }
        if (oldStatus==3){
            throw new BusinessException("已完成订单不能修改");
        }
        //修改订单状态
        order.setStatus(dto.getStatus());
        orderMapper.updateById(order);
        log.info("管理员修改订单状态成功");

    }
}
