package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 陪玩游戏分类实体类
 * 对应数据库表 playmate_game_category
 */
@TableName("playmate_game_category")
public class PlaymateGameCategory {
    /**
     * 分类 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 分类名称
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
     * 获取分类名称
     * 
     * @return 分类名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置分类名称
     * 
     * @param name 分类名称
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
