package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 帖子收藏实体类
 * 对应数据库表 post_favorite
 */
@TableName("post_favorite")
public class PostFavorite {
    /**
     * 收藏 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户 ID
     */
    private Long userId;
    /**
     * 帖子 ID
     */
    private Long postId;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 获取收藏 ID
     * 
     * @return 收藏 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置收藏 ID
     * 
     * @param id 收藏 ID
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
     * 获取帖子 ID
     * 
     * @return 帖子 ID
     */
    public Long getPostId() {
        return postId;
    }

    /**
     * 设置帖子 ID
     * 
     * @param postId 帖子 ID
     */
    public void setPostId(Long postId) {
        this.postId = postId;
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
