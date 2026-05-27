package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 游戏详情实体类
 * 对应数据库表 game_detail
 */
@TableName("game_detail")
public class GameDetail {
    /**
     * 游戏 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 游戏名称
     */
    private String name;
    /**
     * 分类 ID
     */
    private Long categoryId;
    /**
     * 游戏描述
     */
    private String description;
    /**
     * 封面图片 URL
     */
    private String coverImage;
    /**
     * 发行日期
     */
    private LocalDate releaseDate;
    /**
     * 开发商
     */
    private String developer;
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
     * 获取游戏 ID
     * 
     * @return 游戏 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置游戏 ID
     * 
     * @param id 游戏 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取游戏名称
     * 
     * @return 游戏名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置游戏名称
     * 
     * @param name 游戏名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取分类 ID
     * 
     * @return 分类 ID
     */
    public Long getCategoryId() {
        return categoryId;
    }

    /**
     * 设置分类 ID
     * 
     * @param categoryId 分类 ID
     */
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * 获取游戏描述
     * 
     * @return 游戏描述
     */
    public String getDescription() {
        return description;
    }

    /**
     * 设置游戏描述
     * 
     * @param description 游戏描述
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * 获取封面图片 URL
     * 
     * @return 封面图片 URL
     */
    public String getCoverImage() {
        return coverImage;
    }

    /**
     * 设置封面图片 URL
     * 
     * @param coverImage 封面图片 URL
     */
    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    /**
     * 获取发行日期
     * 
     * @return 发行日期
     */
    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    /**
     * 设置发行日期
     * 
     * @param releaseDate 发行日期
     */
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    /**
     * 获取开发商
     * 
     * @return 开发商
     */
    public String getDeveloper() {
        return developer;
    }

    /**
     * 设置开发商
     * 
     * @param developer 开发商
     */
    public void setDeveloper(String developer) {
        this.developer = developer;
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
