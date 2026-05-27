package com.gamehub.controller;

import com.gamehub.common.Result;
import com.gamehub.entity.Order;
import com.gamehub.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单控制器
 * 提供订单管理功能
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 获取当前用户的订单列表（作为买家的订单）
     * @param userId 用户ID
     * @return 订单列表
     */
    @GetMapping("/my")
    public Result<List<Order>> getMyOrders(@RequestParam Long userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        return Result.success(orders);
    }

    /**
     * 获取当前用户作为陪玩的订单列表
     * @param userId 用户ID
     * @return 订单列表
     */
    @GetMapping("/my-playmate")
    public Result<List<Order>> getMyPlaymateOrders(@RequestParam Long userId) {
        List<Order> orders = orderService.getOrdersByPlaymateId(userId);
        return Result.success(orders);
    }

    /**
     * 获取订单详情
     * @param id 订单ID
     * @return 订单详情
     */
    @GetMapping("/{id}")
    public Result<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return Result.success(order);
    }

    /**
     * 创建订单
     * @param order 订单信息
     * @return 创建的订单
     */
    @PostMapping
    public Result<Order> createOrder(@RequestBody Order order) {
        Order created = orderService.createOrder(order);
        return Result.success("订单创建成功", created);
    }

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新状态
     * @return 更新后的订单
     */
    @PutMapping("/{id}/status")
    public Result<Order> updateOrderStatus(@PathVariable Long id, @RequestParam Integer status) {
        Order order = orderService.updateOrderStatus(id, status);
        return Result.success("状态更新成功", order);
    }

    /**
     * 取消订单
     * @param id 订单ID
     * @return 操作结果
     */
    @PutMapping("/{id}/cancel")
    public Result<Void> cancelOrder(@PathVariable Long id) {
        orderService.updateOrderStatus(id, 3); // 3-已取消
        return Result.successWithMessage("订单已取消");
    }
}
