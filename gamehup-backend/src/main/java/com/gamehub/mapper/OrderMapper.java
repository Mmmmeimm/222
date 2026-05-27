package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单 Mapper 接口
 * 提供订单数据访问操作
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 根据用户ID查询订单列表
     * @param userId 用户ID
     * @return 订单列表
     */
    List<Order> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据陪玩ID查询订单列表
     * @param playmateId 陪玩ID
     * @return 订单列表
     */
    List<Order> selectByPlaymateId(@Param("playmateId") Long playmateId);

    /**
     * 根据状态查询订单列表
     * @param status 订单状态
     * @return 订单列表
     */
    List<Order> selectByStatus(@Param("status") Integer status);
}