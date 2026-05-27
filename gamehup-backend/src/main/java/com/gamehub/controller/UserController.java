package com.gamehub.controller;

import com.gamehub.common.Result;
import com.gamehub.entity.User;
import com.gamehub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 用户控制器
 * 提供用户信息获取和用户统计等功能
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 获取用户信息
     * @param id 用户ID
     * @return 用户信息（不包含密码）
     */
    @GetMapping("/{id}")
    public Result<User> getUser(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPassword(null); // 不返回密码
        return Result.success(user);
    }

    /**
     * 获取用户统计数据
     * @param id 用户ID
     * @return 用户统计数据
     */
    @GetMapping("/{id}/stats")
    public Result<Map<String, Object>> getUserStats(@PathVariable Long id) {
        Map<String, Object> stats = userService.getUserStats(id);
        return Result.success(stats);
    }

    /**
     * 更新当前用户个人资料
     * @param user 用户信息
     * @return 更新后的用户信息
     */
    @PutMapping("/profile")
    public Result<User> updateProfile(@RequestBody User user) {
        User updated = userService.updateProfile(user);
        updated.setPassword(null); // 不返回密码
        return Result.success(updated);
    }

    /**
     * 获取当前登录用户信息
     * @return 当前用户信息
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser() {
        User user = userService.getCurrentUser();
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }
}
