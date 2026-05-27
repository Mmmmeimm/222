package com.gamehub.controller;

import com.gamehub.common.Result;
import com.gamehub.entity.*;
import com.gamehub.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 管理员控制器
 * 提供管理员相关的API接口，包括统计数据、用户管理、游戏管理、帖子管理、陪玩管理等功能
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * 获取系统统计数据
     * @return 包含用户数、管理员数、陪玩数、游戏数、帖子数、订单数等统计信息
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = adminService.getStats();
        return Result.success(stats);
    }

    /**
     * 获取所有用户列表
     * @return 用户列表
     */
    @GetMapping("/users")
    public Result<List<User>> getUsers() {
        List<User> users = adminService.getAllUsers();
        return Result.success(users);
    }

    /**
     * 删除指定用户
     * @param id 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/users/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取所有游戏列表
     * @return 游戏列表
     */
    @GetMapping("/games")
    public Result<List<GameDetail>> getGames() {
        List<GameDetail> games = adminService.getAllGames();
        return Result.success(games);
    }

    /**
     * 获取所有游戏分类列表
     * @return 游戏分类列表
     */
    @GetMapping("/game-categories")
    public Result<List<GameCategory>> getGameCategories() {
        List<GameCategory> categories = adminService.getAllGameCategories();
        return Result.success(categories);
    }

    /**
     * 添加新的游戏分类
     * @param category 游戏分类信息
     * @return 添加后的游戏分类
     */
    @PostMapping("/game-categories")
    public Result<GameCategory> addGameCategory(@RequestBody GameCategory category) {
        GameCategory saved = adminService.addGameCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新游戏分类信息
     * @param id 游戏分类ID
     * @param category 更新后的游戏分类信息
     * @return 更新后的游戏分类
     */
    @PutMapping("/game-categories/{id}")
    public Result<GameCategory> updateGameCategory(@PathVariable Long id, @RequestBody GameCategory category) {
        GameCategory updated = adminService.updateGameCategory(id, category);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除指定游戏分类
     * @param id 游戏分类ID
     * @return 操作结果
     */
    @DeleteMapping("/game-categories/{id}")
    public Result<Void> deleteGameCategory(@PathVariable Long id) {
        adminService.deleteGameCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 添加新游戏
     * @param game 游戏信息
     * @return 添加后的游戏
     */
    @PostMapping("/games")
    public Result<GameDetail> addGame(@RequestBody GameDetail game) {
        GameDetail saved = adminService.addGame(game);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新游戏信息
     * @param id 游戏ID
     * @param game 更新后的游戏信息
     * @return 更新后的游戏
     */
    @PutMapping("/games/{id}")
    public Result<GameDetail> updateGame(@PathVariable Long id, @RequestBody GameDetail game) {
        GameDetail updated = adminService.updateGame(id, game);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除指定游戏
     * @param id 游戏ID
     * @return 操作结果
     */
    @DeleteMapping("/games/{id}")
    public Result<Void> deleteGame(@PathVariable Long id) {
        adminService.deleteGame(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取所有帖子列表
     * @return 帖子列表
     */
    @GetMapping("/posts")
    public Result<List<PostDetail>> getPosts() {
        List<PostDetail> posts = adminService.getAllPosts();
        return Result.success(posts);
    }

    /**
     * 获取所有帖子分类列表
     * @return 帖子分类列表
     */
    @GetMapping("/post-categories")
    public Result<List<PostCategory>> getPostCategories() {
        List<PostCategory> categories = adminService.getAllPostCategories();
        return Result.success(categories);
    }

    /**
     * 添加新的帖子分类
     * @param category 帖子分类信息
     * @return 添加后的帖子分类
     */
    @PostMapping("/post-categories")
    public Result<PostCategory> addPostCategory(@RequestBody PostCategory category) {
        PostCategory saved = adminService.addPostCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 删除指定帖子分类
     * @param id 帖子分类ID
     * @return 操作结果
     */
    @DeleteMapping("/post-categories/{id}")
    public Result<Void> deletePostCategory(@PathVariable Long id) {
        adminService.deletePostCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 更新帖子状态
     * @param id 帖子ID
     * @param status 新的状态值
     * @return 更新后的帖子
     */
    @PutMapping("/posts/{id}/status")
    public Result<PostDetail> updatePostStatus(@PathVariable Long id, @RequestParam int status) {
        PostDetail updated = adminService.updatePostStatus(id, status);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除指定帖子
     * @param id 帖子ID
     * @return 操作结果
     */
    @DeleteMapping("/posts/{id}")
    public Result<Void> deletePost(@PathVariable Long id) {
        adminService.deletePost(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取指定帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    @GetMapping("/posts/{postId}/comments")
    public Result<List<Comment>> getPostComments(@PathVariable Long postId) {
        List<Comment> comments = adminService.getPostComments(postId);
        return Result.success(comments);
    }

    /**
     * 获取所有评论列表
     * @return 评论列表
     */
    @GetMapping("/comments")
    public Result<List<Comment>> getComments() {
        List<Comment> comments = adminService.getAllComments();
        return Result.success(comments);
    }

    /**
     * 更新评论状态
     * @param id 评论ID
     * @param status 新的状态值
     * @return 更新后的评论
     */
    @PutMapping("/comments/{id}/status")
    public Result<Comment> updateCommentStatus(@PathVariable Long id, @RequestParam int status) {
        Comment updated = adminService.updateCommentStatus(id, status);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除指定评论
     * @param id 评论ID
     * @return 操作结果
     */
    @DeleteMapping("/comments/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        adminService.deleteComment(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取陪玩申请列表
     * @param status 申请状态，-1表示所有状态
     * @return 陪玩申请列表
     */
    @GetMapping("/playmate-applications")
    public Result<List<PlaymateApplication>> getPlaymateApplications(@RequestParam(defaultValue = "-1") int status) {
        List<PlaymateApplication> applications = adminService.getPlaymateApplications(status);
        return Result.success(applications);
    }

    /**
     * 审核陪玩申请
     * @param id 申请ID
     * @param status 审核状态，1表示通过，其他表示拒绝
     * @param note 审核备注
     * @return 操作结果
     */
    @PutMapping("/playmate-applications/{id}/review")
    public Result<Void> reviewPlaymateApplication(
            @PathVariable Long id,
            @RequestParam int status,
            @RequestParam(required = false) String note) {
        adminService.reviewPlaymateApplication(id, status, note);
        return Result.successWithMessage("审核完成");
    }

    /**
     * 删除陪玩申请
     * @param id 申请ID
     * @return 操作结果
     */
    @DeleteMapping("/playmate-applications/{id}")
    public Result<Void> deletePlaymateApplication(@PathVariable Long id) {
        adminService.deletePlaymateApplication(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取所有陪玩列表
     * @return 陪玩列表
     */
    @GetMapping("/playmates")
    public Result<List<Playmate>> getPlaymates() {
        List<Playmate> playmates = adminService.getAllPlaymates();
        return Result.success(playmates);
    }

    /**
     * 更新陪玩状态
     * @param id 陪玩ID
     * @param status 新的状态值
     * @return 更新后的陪玩
     */
    @PutMapping("/playmates/{id}/status")
    public Result<Playmate> updatePlaymateStatus(@PathVariable Long id, @RequestParam int status) {
        Playmate updated = adminService.updatePlaymateStatus(id, status);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除陪玩，同时删除相关的聊天记录、聊天室和订单
     * @param id 陪玩ID
     * @return 操作结果
     */
    @DeleteMapping("/playmates/{id}")
    public Result<Void> deletePlaymate(@PathVariable Long id) {
        adminService.deletePlaymate(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取所有订单列表
     * @return 订单列表
     */
    @GetMapping("/orders")
    public Result<List<Order>> getOrders() {
        List<Order> orders = adminService.getAllOrders();
        return Result.success(orders);
    }

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新的状态值
     * @return 更新后的订单
     */
    @PutMapping("/orders/{id}/status")
    public Result<Order> updateOrderStatus(@PathVariable Long id, @RequestParam int status) {
        Order updated = adminService.updateOrderStatus(id, status);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除指定订单
     * @param id 订单ID
     * @return 操作结果
     */
    @DeleteMapping("/orders/{id}")
    public Result<Void> deleteOrder(@PathVariable Long id) {
        adminService.deleteOrder(id);
        return Result.successWithMessage("删除成功");
    }
}