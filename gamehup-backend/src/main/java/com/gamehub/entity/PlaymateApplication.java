package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 陪玩申请实体类
 * 对应数据库表 playmate_application
 */
@TableName("playmate_application")
public class PlaymateApplication {
    /**
     * 申请 ID（主键，自增）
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
     * 每小时价格
     */
    private BigDecimal pricePerHour;
    /**
     * 个人简介
     */
    private String bio;
    /**
     * 证明图片（多个逗号分隔）
     */
    private String proofImages;
    /**
     * 状态（0-待审核，1-已通过，2-已拒绝）
     */
    private Integer status;
    /**
     * 审核备注
     */
    private String reviewNote;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 获取申请 ID
     * 
     * @return 申请 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置申请 ID
     * 
     * @param id 申请 ID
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
     * 获取证明图片
     * 
     * @return 证明图片
     */
    public String getProofImages() {
        return proofImages;
    }

    /**
     * 设置证明图片
     * 
     * @param proofImages 证明图片
     */
    public void setProofImages(String proofImages) {
        this.proofImages = proofImages;
    }

    /**
     * 获取状态
     * 
     * @return 状态（0-待审核，1-已通过，2-已拒绝）
     */
    public Integer getStatus() {
        return status;
    }

    /**
     * 设置状态
     * 
     * @param status 状态（0-待审核，1-已通过，2-已拒绝）
     */
    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * 获取审核备注
     * 
     * @return 审核备注
     */
    public String getReviewNote() {
        return reviewNote;
    }

    /**
     * 设置审核备注
     * 
     * @param reviewNote 审核备注
     */
    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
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
