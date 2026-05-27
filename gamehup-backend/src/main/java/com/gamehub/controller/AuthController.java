package com.gamehub.controller;

import com.gamehub.common.Result;
import com.gamehub.entity.User;
import com.gamehub.service.UserService;
import com.gamehub.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器
 * 提供用户注册、登录、用户信息获取和更新等认证相关功能
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 用户注册
     * @param user 用户注册信息
     * @return 注册后的用户信息
     */
    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        User registered = userService.register(user);
        return Result.success("注册成功", registered);
    }

    /**
     * 用户登录
     * @param request 包含用户名和密码的登录请求
     * @return 包含JWT令牌和用户信息的登录结果
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");
        User user = userService.login(username, password);
        String token = jwtUtil.generateToken(user.getId());
        
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("user", user);
        return Result.success("登录成功", result);
    }

    /**
     * 获取指定用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/user/{id}")
    public Result<User> getUser(@PathVariable Long id) {
        User user = userService.getById(id);
        return Result.success(user);
    }

    /**
     * 更新用户信息
     * @param user 更新后的用户信息
     * @return 更新后的用户信息
     */
    @PutMapping("/user")
    public Result<User> updateUser(@RequestBody User user) {
        User updated = userService.update(user);
        return Result.success("更新成功", updated);
    }
}
