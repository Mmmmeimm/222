package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.gamehub.entity.Order;
import com.gamehub.exception.BusinessException;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.OrderMapper;
import com.gamehub.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单服务实现类
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("created_at");
        return orderMapper.selectList(wrapper);
    }

    @Override
    public List<Order> getOrdersByPlaymateId(Long playmateId) {
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        wrapper.eq("playmate_id", playmateId);
        wrapper.orderByDesc("created_at");
        return orderMapper.selectList(wrapper);
    }

    @Override
    public Order getOrderById(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new ResourceNotFoundException("订单不存在");
        }
        return order;
    }

    @Override
    public Order createOrder(Order order) {
        if (order.getUserId() == null || order.getPlaymateId() == null) {
            throw new BusinessException("订单信息不完整");
        }
        if (order.getHours() == null || order.getHours() <= 0) {
            throw new BusinessException("时长必须大于0");
        }
        order.setStatus(0); // 0-待确认
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.insert(order);
        return order;
    }

    @Override
    public Order updateOrderStatus(Long id, Integer status) {
        Order order = getOrderById(id);
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        orderMapper.updateById(order);
        return order;
    }
}
