package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 帖子详情实体类
 * 对应数据库表 post_detail
 */
@TableName("post_detail")
public class PostDetail {
    /**
     * 帖子 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户 ID
     */
    private Long userId;
    /**
     * 分类 ID
     */
    private Long categoryId;
    /**
     * 标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;
    /**
     * 图片（多个逗号分隔）
     */
    private String images;
    /**
     * 点赞数
     */
    private Integer likes;
    /**
     * 收藏数
     */
    private Integer favorites;
    /**
     * 浏览数
     */
    private Integer views;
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
     * 获取帖子 ID
     * 
     * @return 帖子 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置帖子 ID
     * 
     * @param id 帖子 ID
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
     * 获取标题
     * 
     * @return 标题
     */
    public String getTitle() {
        return title;
    }

    /**
     * 设置标题
     * 
     * @param title 标题
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 获取内容
     * 
     * @return 内容
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置内容
     * 
     * @param content 内容
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * 获取图片
     * 
     * @return 图片
     */
    public String getImages() {
        return images;
    }

    /**
     * 设置图片
     * 
     * @param images 图片
     */
    public void setImages(String images) {
        this.images = images;
    }

    /**
     * 获取点赞数
     * 
     * @return 点赞数
     */
    public Integer getLikes() {
        return likes;
    }

    /**
     * 设置点赞数
     * 
     * @param likes 点赞数
     */
    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    /**
     * 获取收藏数
     * 
     * @return 收藏数
     */
    public Integer getFavorites() {
        return favorites;
    }

    /**
     * 设置收藏数
     * 
     * @param favorites 收藏数
     */
    public void setFavorites(Integer favorites) {
        this.favorites = favorites;
    }

    /**
     * 获取浏览数
     * 
     * @return 浏览数
     */
    public Integer getViews() {
        return views;
    }

    /**
     * 设置浏览数
     * 
     * @param views 浏览数
     */
    public void setViews(Integer views) {
        this.views = views;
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
