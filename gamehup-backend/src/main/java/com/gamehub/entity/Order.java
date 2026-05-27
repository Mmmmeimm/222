package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 * 对应数据库表 order
 */
@TableName("`order`")
public class Order {
    /**
     * 订单 ID（主键，自增）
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
     * 游戏分类 ID
     */
    private Long gameCategoryId;
    /**
     * 时长（小时）
     */
    private Integer hours;
    /**
     * 总价
     */
    private BigDecimal totalPrice;
    /**
     * 状态（0-待确认，1-进行中，2-已完成，3-已取消）
     */
    private Integer status;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 获取订单 ID
     * 
     * @return 订单 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置订单 ID
     * 
     * @param id 订单 ID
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
     * 获取游戏分类 ID
     * 
     * @return 游戏分类 ID
     */
    public Long getGameCategoryId() {
        return gameCategoryId;
    }

    /**
     * 设置游戏分类 ID
     * 
     * @param gameCategoryId 游戏分类 ID
     */
    public void setGameCategoryId(Long gameCategoryId) {
        this.gameCategoryId = gameCategoryId;
    }

    /**
     * 获取时长
     * 
     * @return 时长（小时）
     */
    public Integer getHours() {
        return hours;
    }

    /**
     * 设置时长
     * 
     * @param hours 时长（小时）
     */
    public void setHours(Integer hours) {
        this.hours = hours;
    }

    /**
     * 获取总价
     * 
     * @return 总价
     */
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    /**
     * 设置总价
     * 
     * @param totalPrice 总价
     */
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    /**
     * 获取状态
     * 
     * @return 状态（0-待确认，1-进行中，2-已完成，3-已取消）
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置状态
     * 
     * @param status 状态（0-待确认，1-进行中，2-已完成，3-已取消）
     */
    public void setStatus(Integer status) {
        this.status = status;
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

    /**
     * 获取更新时间
     * 
     * @return 更新时间
     */
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    /**
     * 设置更新时间
     * 
     * @param updatedAt 更新时间
     */
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
