package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 聊天消息实体类
 * 对应数据库表 chat_message
 */
@TableName("chat_message")
public class ChatMessage {
    /**
     * 消息 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 聊天室 ID
     */
    private Long roomId;
    /**
     * 发送者 ID
     */
    private Long senderId;
    /**
     * 消息内容
     */
    private String content;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 获取消息 ID
     * 
     * @return 消息 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置消息 ID
     * 
     * @param id 消息 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取聊天室 ID
     * 
     * @return 聊天室 ID
     */
    public Long getRoomId() {
        return roomId;
    }

    /**
     * 设置聊天室 ID
     * 
     * @param roomId 聊天室 ID
     */
    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    /**
     * 获取发送者 ID
     * 
     * @return 发送者 ID
     */
    public Long getSenderId() {
        return senderId;
    }

    /**
     * 设置发送者 ID
     * 
     * @param senderId 发送者 ID
     */
    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    /**
     * 获取消息内容
     * 
     * @return 消息内容
     */
    public String getContent() {
        return content;
    }

    /**
     * 设置消息内容
     * 
     * @param content 消息内容
     */
    public void setContent(String content) {
        this.content = content;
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
