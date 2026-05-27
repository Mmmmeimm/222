package com.gamehub.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.common.Result;
import com.gamehub.entity.*;
import com.gamehub.service.PlaymateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 陪玩控制器
 * 提供陪玩分类管理、陪玩列表查询、陪玩申请审核、订单管理和聊天管理等功能
 */
@RestController
@RequestMapping("/api/playmates")
public class PlaymateController {

    @Autowired
    private PlaymateService playmateService;

    /**
     * 获取所有陪玩游戏分类
     * @return 陪玩游戏分类列表
     */
    @GetMapping("/game-categories")
    public Result<List<PlaymateGameCategory>> getGameCategories() {
        List<PlaymateGameCategory> categories = playmateService.getAllGameCategories();
        return Result.success(categories);
    }

    /**
     * 添加陪玩游戏分类
     * @param category 陪玩游戏分类信息
     * @return 添加后的陪玩游戏分类
     */
    @PostMapping("/game-categories")
    public Result<PlaymateGameCategory> addGameCategory(@RequestBody PlaymateGameCategory category) {
        PlaymateGameCategory saved = playmateService.saveGameCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新陪玩游戏分类
     * @param id 陪玩游戏分类ID
     * @param category 更新后的陪玩游戏分类信息
     * @return 更新后的陪玩游戏分类
     */
    @PutMapping("/game-categories/{id}")
    public Result<PlaymateGameCategory> updateGameCategory(@PathVariable Long id, @RequestBody PlaymateGameCategory category) {
        category.setId(id);
        PlaymateGameCategory saved = playmateService.saveGameCategory(category);
        return Result.success("更新成功", saved);
    }

    /**
     * 删除陪玩游戏分类
     * @param id 陪玩游戏分类ID
     * @return 操作结果
     */
    @DeleteMapping("/game-categories/{id}")
    public Result<Void> deleteGameCategory(@PathVariable Long id) {
        playmateService.deleteGameCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取陪玩段位分类列表
     * @param gameCategoryId 游戏分类ID，可选
     * @return 陪玩段位分类列表
     */
    @GetMapping("/rank-categories")
    public Result<List<PlaymateRankCategory>> getRankCategories(@RequestParam(required = false) Long gameCategoryId) {
        List<PlaymateRankCategory> categories;
        if (gameCategoryId != null) {
            categories = playmateService.getRankCategoriesByGame(gameCategoryId);
        } else {
            categories = playmateService.getAllRankCategories();
        }
        return Result.success(categories);
    }

    /**
     * 添加陪玩段位分类
     * @param category 陪玩段位分类信息
     * @return 添加后的陪玩段位分类
     */
    @PostMapping("/rank-categories")
    public Result<PlaymateRankCategory> addRankCategory(@RequestBody PlaymateRankCategory category) {
        PlaymateRankCategory saved = playmateService.saveRankCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新陪玩段位分类
     * @param id 陪玩段位分类ID
     * @param category 更新后的陪玩段位分类信息
     * @return 更新后的陪玩段位分类
     */
    @PutMapping("/rank-categories/{id}")
    public Result<PlaymateRankCategory> updateRankCategory(@PathVariable Long id, @RequestBody PlaymateRankCategory category) {
        category.setId(id);
        PlaymateRankCategory saved = playmateService.saveRankCategory(category);
        return Result.success("更新成功", saved);
    }

    /**
     * 删除陪玩段位分类
     * @param id 陪玩段位分类ID
     * @return 操作结果
     */
    @DeleteMapping("/rank-categories/{id}")
    public Result<Void> deleteRankCategory(@PathVariable Long id) {
        playmateService.deleteRankCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取所有陪玩价格分类
     * @return 陪玩价格分类列表
     */
    @GetMapping("/price-categories")
    public Result<List<PlaymatePriceCategory>> getPriceCategories() {
        List<PlaymatePriceCategory> categories = playmateService.getAllPriceCategories();
        return Result.success(categories);
    }

    /**
     * 添加陪玩价格分类
     * @param category 陪玩价格分类信息
     * @return 添加后的陪玩价格分类
     */
    @PostMapping("/price-categories")
    public Result<PlaymatePriceCategory> addPriceCategory(@RequestBody PlaymatePriceCategory category) {
        PlaymatePriceCategory saved = playmateService.savePriceCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新陪玩价格分类
     * @param id 陪玩价格分类ID
     * @param category 更新后的陪玩价格分类信息
     * @return 更新后的陪玩价格分类
     */
    @PutMapping("/price-categories/{id}")
    public Result<PlaymatePriceCategory> updatePriceCategory(@PathVariable Long id, @RequestBody PlaymatePriceCategory category) {
        category.setId(id);
        PlaymatePriceCategory saved = playmateService.savePriceCategory(category);
        return Result.success("更新成功", saved);
    }

    /**
     * 删除陪玩价格分类
     * @param id 陪玩价格分类ID
     * @return 操作结果
     */
    @DeleteMapping("/price-categories/{id}")
    public Result<Void> deletePriceCategory(@PathVariable Long id) {
        playmateService.deletePriceCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 分页获取陪玩列表
     * @param page 页码，默认1
     * @param size 每页大小，默认10
     * @param gameCategoryId 游戏分类ID，可选
     * @param rankCategoryId 段位分类ID，可选
     * @param priceCategoryId 价格分类ID，可选
     * @param userId 用户ID，可选
     * @return 分页的陪玩列表
     */
    @GetMapping
    public Result<IPage<Playmate>> getPlaymates(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long gameCategoryId,
            @RequestParam(required = false) Long rankCategoryId,
            @RequestParam(required = false) Long priceCategoryId,
            @RequestParam(required = false) Long userId) {
        IPage<Playmate> playmates = playmateService.getPlaymatesByPage(page, size, gameCategoryId, rankCategoryId, priceCategoryId, userId);
        return Result.success(playmates);
    }

    /**
     * 获取陪玩详情
     * @param id 陪玩ID
     * @return 陪玩详情
     */
    @GetMapping("/{id}")
    public Result<Playmate> getPlaymate(@PathVariable Long id) {
        Playmate playmate = playmateService.getPlaymateById(id);
        return Result.success(playmate);
    }

    /**
     * 提交陪玩申请
     * @param application 陪玩申请信息
     * @return 提交后的陪玩申请
     */
    @PostMapping("/apply")
    public Result<PlaymateApplication> apply(@RequestBody PlaymateApplication application) {
        PlaymateApplication saved = playmateService.apply(application);
        return Result.success("申请提交成功", saved);
    }

    /**
     * 获取陪玩申请列表
     * @param status 申请状态，-1表示所有状态
     * @return 陪玩申请列表
     */
    @GetMapping("/applications")
    public Result<List<PlaymateApplication>> getApplications(@RequestParam(defaultValue = "-1") int status) {
        List<PlaymateApplication> applications = playmateService.getApplications(status);
        return Result.success(applications);
    }

    /**
     * 审核陪玩申请
     * @param id 申请ID
     * @param status 审核状态
     * @param note 审核备注，可选
     * @return 操作结果
     */
    @PutMapping("/applications/{id}/review")
    public Result<Void> reviewApplication(
            @PathVariable Long id,
            @RequestParam int status,
            @RequestParam(required = false) String note) {
        playmateService.reviewApplication(id, status, note);
        return Result.successWithMessage("审核完成");
    }

    /**
     * 创建订单
     * @param order 订单信息
     * @return 创建后的订单
     */
    @PostMapping("/orders")
    public Result<Order> createOrder(@RequestBody Order order) {
        Order saved = playmateService.createOrder(order);
        return Result.success("下单成功", saved);
    }

    /**
     * 分页获取订单列表
     * @param page 页码，默认1
     * @param size 每页大小，默认10
     * @param userId 用户ID，可选
     * @param playmateId 陪玩ID，可选
     * @param status 订单状态，可选
     * @return 分页的订单列表
     */
    @GetMapping("/orders")
    public Result<IPage<Order>> getOrders(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long playmateId,
            @RequestParam(required = false) Integer status) {
        IPage<Order> orders = playmateService.getOrdersByPage(page, size, userId, playmateId, status);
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
        Order updated = playmateService.updateOrderStatus(id, status);
        return Result.success("更新成功", updated);
    }

    /**
     * 创建聊天室
     * @param userId 用户ID
     * @param playmateId 陪玩ID
     * @param orderId 订单ID，可选
     * @return 创建的聊天室
     */
    @PostMapping("/chat")
    public Result<ChatRoom> createChatRoom(
            @RequestParam Long userId,
            @RequestParam Long playmateId,
            @RequestParam(required = false) Long orderId) {
        ChatRoom room = playmateService.createChatRoom(userId, playmateId, orderId);
        return Result.success(room);
    }

    /**
     * 获取聊天室消息
     * @param roomId 聊天室ID
     * @return 消息列表
     */
    @GetMapping("/chat/messages")
    public Result<List<ChatMessage>> getMessages(@RequestParam Long roomId) {
        List<ChatMessage> messages = playmateService.getMessages(roomId);
        return Result.success(messages);
    }

    /**
     * 发送聊天消息
     * @param message 消息信息
     * @return 发送的消息
     */
    @PostMapping("/chat/messages")
    public Result<ChatMessage> sendMessage(@RequestBody ChatMessage message) {
        ChatMessage saved = playmateService.sendMessage(message);
        return Result.success(saved);
    }
}
