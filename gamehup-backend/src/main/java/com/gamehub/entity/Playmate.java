package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 陪玩实体类
 * 对应数据库表 playmate
 */
@TableName("playmate")
public class Playmate {
    /**
     * 陪玩 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户 ID
     */
    private Long userId;
    /**
     * 游戏分类 ID
     */
    private Long gameCategoryId;
    /**
     * 段位分类 ID
     */
    private Long rankCategoryId;
    /**
     * 价格分类 ID
     */
    private Long priceCategoryId;
    /**
     * 每小时价格
     */
    private BigDecimal pricePerHour;
    /**
     * 订单数
     */
    private Integer orderCount;
    /**
     * 个人简介
     */
    private String bio;
    /**
     * 状态（0-禁用，1-启用）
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
     * 获取陪玩 ID
     * 
     * @return 陪玩 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置陪玩 ID
     * 
     * @param id 陪玩 ID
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
     * 获取段位分类 ID
     * 
     * @return 段位分类 ID
     */
    public Long getRankCategoryId() {
        return rankCategoryId;
    }

    /**
     * 设置段位分类 ID
     * 
     * @param rankCategoryId 段位分类 ID
     */
    public void setRankCategoryId(Long rankCategoryId) {
        this.rankCategoryId = rankCategoryId;
    }

    /**
     * 获取价格分类 ID
     * 
     * @return 价格分类 ID
     */
    public Long getPriceCategoryId() {
        return priceCategoryId;
    }

    /**
     * 设置价格分类 ID
     * 
     * @param priceCategoryId 价格分类 ID
     */
    public void setPriceCategoryId(Long priceCategoryId) {
        this.priceCategoryId = priceCategoryId;
    }

    /**
     * 获取每小时价格
     * 
     * @return 每小时价格
     */
    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    /**
     * 设置每小时价格
     * 
     * @param pricePerHour 每小时价格
     */
    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    /**
     * 获取订单数
     * 
     * @return 订单数
     */
    public Integer getOrderCount() {
        return orderCount;
    }

    /**
     * 设置订单数
     * 
     * @param orderCount 订单数
     */
    public void setOrderCount(Integer orderCount) {
        this.orderCount = orderCount;
    }

    /**
     * 获取个人简介
     * 
     * @return 个人简介
     */
    public String getBio() {
        return bio;
    }

    /**
     * 设置个人简介
     * 
     * @param bio 个人简介
     */
    public void setBio(String bio) {
        this.bio = bio;
    }

    /**
     * 获取状态
     * 
     * @return 状态（0-禁用，1-启用）
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置状态
     * 
     * @param status 状态（0-禁用，1-启用）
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
