package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 陪玩段位分类实体类
 * 对应数据库表 playmate_rank_category
 */
@TableName("playmate_rank_category")
public class PlaymateRankCategory {
    /**
     * 分类 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 游戏分类 ID
     */
    private Long gameCategoryId;
    /**
     * 段位名称
     */
    private String name;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 获取分类 ID
     * 
     * @return 分类 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置分类 ID
     * 
     * @param id 分类 ID
     */
    public void setId(Long id) {
        this.id = id;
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
     * 获取段位名称
     * 
     * @return 段位名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置段位名称
     * 
     * @param name 段位名称
     */
    public void setName(String name) {
        this.name = name;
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
