package com.gamehub.service;

import com.gamehub.entity.*;

import java.util.List;
import java.util.Map;

/**
 * 管理员服务接口
 * 提供管理员相关的业务功能，包括统计数据、用户管理、游戏管理、帖子管理、陪玩管理等
 */
public interface AdminService {

    /**
     * 获取系统统计数据
     * @return 包含用户数、管理员数、陪玩数、游戏数、帖子数、订单数等统计信息
     */
    Map<String, Object> getStats();

    /**
     * 获取所有用户列表
     * @return 用户列表
     */
    List<User> getAllUsers();

    /**
     * 删除指定用户
     * @param id 用户ID
     */
    void deleteUser(Long id);

    /**
     * 获取所有游戏列表
     * @return 游戏列表
     */
    List<GameDetail> getAllGames();

    /**
     * 获取所有游戏分类列表
     * @return 游戏分类列表
     */
    List<GameCategory> getAllGameCategories();

    /**
     * 添加新的游戏分类
     * @param category 游戏分类信息
     * @return 添加后的游戏分类
     */
    GameCategory addGameCategory(GameCategory category);

    /**
     * 更新游戏分类信息
     * @param id 游戏分类ID
     * @param category 更新后的游戏分类信息
     * @return 更新后的游戏分类
     */
    GameCategory updateGameCategory(Long id, GameCategory category);

    /**
     * 删除指定游戏分类
     * @param id 游戏分类ID
     */
    void deleteGameCategory(Long id);

    /**
     * 添加新游戏
     * @param game 游戏信息
     * @return 添加后的游戏
     */
    GameDetail addGame(GameDetail game);

    /**
     * 更新游戏信息
     * @param id 游戏ID
     * @param game 更新后的游戏信息
     * @return 更新后的游戏
     */
    GameDetail updateGame(Long id, GameDetail game);

    /**
     * 删除指定游戏
     * @param id 游戏ID
     */
    void deleteGame(Long id);

    /**
     * 获取所有帖子列表
     * @return 帖子列表
     */
    List<PostDetail> getAllPosts();

    /**
     * 获取所有帖子分类列表
     * @return 帖子分类列表
     */
    List<PostCategory> getAllPostCategories();

    /**
     * 添加新的帖子分类
     * @param category 帖子分类信息
     * @return 添加后的帖子分类
     */
    PostCategory addPostCategory(PostCategory category);

    /**
     * 删除指定帖子分类
     * @param id 帖子分类ID
     */
    void deletePostCategory(Long id);

    /**
     * 更新帖子状态
     * @param id 帖子ID
     * @param status 新的状态值
     * @return 更新后的帖子
     */
    PostDetail updatePostStatus(Long id, int status);

    /**
     * 删除指定帖子
     * @param id 帖子ID
     */
    void deletePost(Long id);

    /**
     * 获取指定帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    List<Comment> getPostComments(Long postId);

    /**
     * 获取所有评论列表
     * @return 评论列表
     */
    List<Comment> getAllComments();

    /**
     * 更新评论状态
     * @param id 评论ID
     * @param status 新的状态值
     * @return 更新后的评论
     */
    Comment updateCommentStatus(Long id, int status);

    /**
     * 删除指定评论
     * @param id 评论ID
     */
    void deleteComment(Long id);

    /**
     * 获取陪玩申请列表
     * @param status 申请状态，-1表示所有状态
     * @return 陪玩申请列表
     */
    List<PlaymateApplication> getPlaymateApplications(int status);

    /**
     * 审核陪玩申请
     * @param id 申请ID
     * @param status 审核状态，1表示通过，其他表示拒绝
     * @param note 审核备注
     */
    void reviewPlaymateApplication(Long id, int status, String note);

    /**
     * 删除陪玩申请
     * @param id 申请ID
     */
    void deletePlaymateApplication(Long id);

    /**
     * 获取所有陪玩列表
     * @return 陪玩列表
     */
    List<Playmate> getAllPlaymates();

    /**
     * 更新陪玩状态
     * @param id 陪玩ID
     * @param status 新的状态值
     * @return 更新后的陪玩
     */
    Playmate updatePlaymateStatus(Long id, int status);

    /**
     * 删除陪玩，同时删除相关的聊天记录、聊天室和订单
     * @param id 陪玩ID
     */
    void deletePlaymate(Long id);

    /**
     * 获取所有订单列表
     * @return 订单列表
     */
    List<Order> getAllOrders();

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新的状态值
     * @return 更新后的订单
     */
    Order updateOrderStatus(Long id, int status);

    /**
     * 删除指定订单
     * @param id 订单ID
     */
    void deleteOrder(Long id);
}