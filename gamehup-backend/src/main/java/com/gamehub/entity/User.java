package com.gamehub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * 对应数据库表 user
 */
@TableName("user")
public class User {
    /**
     * 用户 ID（主键，自增）
     */
    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码（加密存储）
     */
    private String password;
    /**
     * 昵称
     */
    private String nickname;
    /**
     * 头像 URL
     */
    private String avatar;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 个人简介
     */
    private String bio;
    /**
     * 游戏偏好
     */
    private String gamePreference;
    /**
     * 是否为陪玩（0-否，1-是）
     */
    private Integer isPlaymate;
    /**
     * 是否为管理员（0-否，1-是）
     */
    private Integer isAdmin;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 获取用户 ID
     * 
     * @return 用户 ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置用户 ID
     * 
     * @param id 用户 ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取用户名
     * 
     * @return 用户名
     */
    public String getUsername() {
        return username;
    }

    /**
     * 设置用户名
     * 
     * @param username 用户名
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * 获取密码
     * 
     * @return 密码
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置密码
     * 
     * @param password 密码
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取昵称
     * 
     * @return 昵称
     */
    public String getNickname() {
        return nickname;
    }

    /**
     * 设置昵称
     * 
     * @param nickname 昵称
     */
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    /**
     * 获取头像 URL
     * 
     * @return 头像 URL
     */
    public String getAvatar() {
        return avatar;
    }

    /**
     * 设置头像 URL
     * 
     * @param avatar 头像 URL
     */
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    /**
     * 获取邮箱
     * 
     * @return 邮箱
     */
    public String getEmail() {
        return email;
    }

    /**
     * 设置邮箱
     * 
     * @param email 邮箱
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * 获取手机号
     * 
     * @return 手机号
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 设置手机号
     * 
     * @param phone 手机号
     */
    public void setPhone(String phone) {
        this.phone = phone;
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
     * 获取游戏偏好
     * 
     * @return 游戏偏好
     */
    public String getGamePreference() {
        return gamePreference;
    }

    /**
     * 设置游戏偏好
     * 
     * @param gamePreference 游戏偏好
     */
    public void setGamePreference(String gamePreference) {
        this.gamePreference = gamePreference;
    }

    /**
     * 获取是否为陪玩
     * 
     * @return 是否为陪玩（0-否，1-是）
     */
    public Integer getIsPlaymate() {
        return isPlaymate;
    }

    /**
     * 设置是否为陪玩
     * 
     * @param isPlaymate 是否为陪玩（0-否，1-是）
     */
    public void setIsPlaymate(Integer isPlaymate) {
        this.isPlaymate = isPlaymate;
    }

    /**
     * 获取是否为管理员
     * 
     * @return 是否为管理员（0-否，1-是）
     */
    public Integer getIsAdmin() {
        return isAdmin;
    }

    /**
     * 设置是否为管理员
     * 
     * @param isAdmin 是否为管理员（0-否，1-是）
     */
    public void setIsAdmin(Integer isAdmin) {
        this.isAdmin = isAdmin;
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
