package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.gamehub.entity.User;
import com.gamehub.exception.BusinessException;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.OrderMapper;
import com.gamehub.mapper.PostDetailMapper;
import com.gamehub.mapper.PostFavoriteMapper;
import com.gamehub.mapper.PostLikeMapper;
import com.gamehub.mapper.UserMapper;
import com.gamehub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 用户服务实现类
 * 提供用户注册、登录、用户信息管理和用户统计等功能
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PostDetailMapper postDetailMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private PostLikeMapper postLikeMapper;

    @Autowired
    private PostFavoriteMapper postFavoriteMapper;

    /**
     * 用户注册
     * @param user 用户注册信息
     * @return 注册后的用户
     */
    @Override
    public User register(User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", user.getUsername());
        if (userMapper.exists(wrapper)) {
            throw new BusinessException("用户名已存在");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getIsPlaymate() == null) {
            user.setIsPlaymate(0);
        }
        if (user.getIsAdmin() == null) {
            user.setIsAdmin(0);
        }
        userMapper.insert(user);
        return user;
    }

    /**
     * 用户登录
     * @param username 用户名
     * @param password 密码
     * @return 登录用户信息
     */
    @Override
    public User login(String username, String password) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        User user = userMapper.selectOne(wrapper);
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        return user;
    }

    /**
     * 根据ID获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    @Override
    public User getById(Long id) {
        if (id == null) return null;
        User user = userMapper.selectById(id);
        return user;
    }

    /**
     * 更新用户信息
     * @param user 用户信息
     * @return 更新后的用户
     */
    @Override
    public User update(User user) {
        userMapper.updateById(user);
        return userMapper.selectById(user.getId());
    }

    /**
     * 删除用户
     * @param id 用户ID
     */
    @Override
    public void delete(Long id) {
        userMapper.deleteById(id);
    }

    /**
     * 获取用户统计数据
     * @param userId 用户ID
     * @return 统计数据
     */
    @Override
    public Map<String, Object> getUserStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        
        // 查询帖子数量
        QueryWrapper<com.gamehub.entity.PostDetail> postWrapper = new QueryWrapper<>();
        postWrapper.eq("user_id", userId);
        long postCount = postDetailMapper.selectCount(postWrapper);
        stats.put("postCount", (int) postCount);
        
        // 查询订单数量
        QueryWrapper<com.gamehub.entity.Order> orderWrapper = new QueryWrapper<>();
        orderWrapper.eq("user_id", userId);
        long orderCount = orderMapper.selectCount(orderWrapper);
        
        // 同时查询作为陪玩的订单
        QueryWrapper<com.gamehub.entity.Order> playmateOrderWrapper = new QueryWrapper<>();
        playmateOrderWrapper.eq("playmate_id", userId);
        orderCount += orderMapper.selectCount(playmateOrderWrapper);
        stats.put("orderCount", (int) orderCount);
        
        // 查询用户的所有帖子
        QueryWrapper<com.gamehub.entity.PostDetail> userPostsWrapper = new QueryWrapper<>();
        userPostsWrapper.eq("user_id", userId);
        java.util.List<com.gamehub.entity.PostDetail> userPosts = postDetailMapper.selectList(userPostsWrapper);
        
        // 计算获赞数（自己帖子收到的点赞总和）
        long likeCount = userPosts.stream()
                .mapToLong(post -> post.getLikes() != null ? post.getLikes() : 0)
                .sum();
        stats.put("likeCount", (int) likeCount);
        
        // 计算收藏数（自己帖子收到的收藏总和）
        long collectionCount = userPosts.stream()
                .mapToLong(post -> post.getFavorites() != null ? post.getFavorites() : 0)
                .sum();
        stats.put("collectionCount", (int) collectionCount);
        
        return stats;
    }
}
