package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 聊天室实体类
 * 对应数据库表 chat_room
 */
@TableName("chat_room")
public class ChatRoom {
    /**
     * 聊天室 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户 ID
     */
    private Long userId;
    /**
     * 陪玩 ID
     */
    private Long playmateId;
    /**
     * 订单 ID
     */
    private Long orderId;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 获取聊天室 ID
     * 
     * @return 聊天室 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置聊天室 ID
     * 
     * @param id 聊天室 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取用户 ID
     * 
     * @return 用户 ID
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * 设置用户 ID
     * 
     * @param userId 用户 ID
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * 获取陪玩 ID
     * 
     * @return 陪玩 ID
     */
    public Long getPlaymateId() {
        return playmateId;
    }

    /**
     * 设置陪玩 ID
     * 
     * @param playmateId 陪玩 ID
     */
    public void setPlaymateId(Long playmateId) {
        this.playmateId = playmateId;
    }

    /**
     * 获取订单 ID
     * 
     * @return 订单 ID
     */
    public Long getOrderId() {
        return orderId;
    }

    /**
     * 设置订单 ID
     * 
     * @param orderId 订单 ID
     */
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    /**
     * 获取创建时间
     * 
     * @return 创建时间
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * 设置创建时间
     * 
     * @param createdAt 创建时间
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
