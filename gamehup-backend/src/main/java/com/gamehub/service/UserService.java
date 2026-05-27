package com.gamehub.service;

import com.gamehub.entity.User;

import java.util.Map;

/**
 * 用户服务接口
 * 提供用户注册、登录、用户信息管理和用户统计等功能
 */
public interface UserService {
    /**
     * 用户注册
     * @param user 用户注册信息
     * @return 注册后的用户
     */
    User register(User user);

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录用户信息
     */
    User login(String username, String password);

    /**
     * 根据ID获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    User getById(Long id);

    /**
     * 更新用户信息
     * @param user 用户信息
     * @return 更新后的用户
     */
    User update(User user);

    /**
     * 删除用户
     * @param id 用户ID
     */
    void delete(Long id);

    /**
     * 获取用户统计数据
     * @param userId 用户ID
     * @return 统计数据
     */
    Map<String, Object> getUserStats(Long userId);
}
