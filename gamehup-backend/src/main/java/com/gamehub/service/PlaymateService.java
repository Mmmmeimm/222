package com.gamehub.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.entity.*;

import java.util.List;

/**
 * 陪玩服务接口
 * 提供陪玩分类管理、陪玩管理、陪玩申请审核、订单管理和聊天管理等功能
 */
public interface PlaymateService {
    /**
     * 获取所有陪玩游戏分类
     * @return 陪玩游戏分类列表
     */
    List<PlaymateGameCategory> getAllGameCategories();

    /**
     * 保存或更新陪玩游戏分类
     * @param category 陪玩游戏分类信息
     * @return 保存后的陪玩游戏分类
     */
    PlaymateGameCategory saveGameCategory(PlaymateGameCategory category);

    /**
     * 删除陪玩游戏分类
     * @param id 陪玩游戏分类ID
     */
    void deleteGameCategory(Long id);

    /**
     * 根据游戏分类获取段位分类
     * @param gameCategoryId 游戏分类ID
     * @return 段位分类列表
     */
    List<PlaymateRankCategory> getRankCategoriesByGame(Long gameCategoryId);

    /**
     * 获取所有段位分类
     * @return 段位分类列表
     */
    List<PlaymateRankCategory> getAllRankCategories();

    /**
     * 保存或更新段位分类
     * @param category 段位分类信息
     * @return 保存后的段位分类
     */
    PlaymateRankCategory saveRankCategory(PlaymateRankCategory category);

    /**
     * 删除段位分类
     * @param id 段位分类ID
     */
    void deleteRankCategory(Long id);

    /**
     * 获取所有价格分类
     * @return 价格分类列表
     */
    List<PlaymatePriceCategory> getAllPriceCategories();

    /**
     * 保存或更新价格分类
     * @param category 价格分类信息
     * @return 保存后的价格分类
     */
    PlaymatePriceCategory savePriceCategory(PlaymatePriceCategory category);

    /**
     * 删除价格分类
     * @param id 价格分类ID
     */
    void deletePriceCategory(Long id);

    /**
     * 分页获取陪玩列表
     * @param page 页码
     * @param size 每页大小
     * @param gameCategoryId 游戏分类ID，可选
     * @param rankCategoryId 段位分类ID，可选
     * @param priceCategoryId 价格分类ID，可选
     * @param userId 用户ID，可选
     * @return 分页的陪玩列表
     */
    IPage<Playmate> getPlaymatesByPage(int page, int size, Long gameCategoryId, Long rankCategoryId, Long priceCategoryId, Long userId);

    /**
     * 根据ID获取陪玩详情
     * @param id 陪玩ID
     * @return 陪玩详情
     */
    Playmate getPlaymateById(Long id);

    /**
     * 根据用户ID获取陪玩信息
     * @param userId 用户ID
     * @return 陪玩信息
     */
    Playmate getPlaymateByUserId(Long userId);

    /**
     * 保存或更新陪玩信息
     * @param playmate 陪玩信息
     * @return 保存后的陪玩
     */
    Playmate savePlaymate(Playmate playmate);

    /**
     * 删除陪玩
     * @param id 陪玩ID
     */
    void deletePlaymate(Long id);

    /**
     * 提交陪玩申请
     * @param application 陪玩申请信息
     * @return 提交后的申请
     */
    PlaymateApplication apply(PlaymateApplication application);

    /**
     * 获取陪玩申请列表
     * @param status 申请状态，-1表示所有状态
     * @return 陪玩申请列表
     */
    List<PlaymateApplication> getApplications(int status);

    /**
     * 审核陪玩申请
     * @param id 申请ID
     * @param status 审核状态
     * @param note 审核备注
     */
    void reviewApplication(Long id, int status, String note);

    /**
     * 创建订单
     * @param order 订单信息
     * @return 创建后的订单
     */
    Order createOrder(Order order);

    /**
     * 分页获取订单列表
     * @param page 页码
     * @param size 每页大小
     * @param userId 用户ID，可选
     * @param playmateId 陪玩ID，可选
     * @param status 订单状态，可选
     * @return 分页的订单列表
     */
    IPage<Order> getOrdersByPage(int page, int size, Long userId, Long playmateId, Integer status);

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新的状态值
     * @return 更新后的订单
     */
    Order updateOrderStatus(Long id, int status);

    /**
     * 创建聊天室
     * @param userId 用户ID
     * @param playmateId 陪玩ID
     * @param orderId 订单ID，可选
     * @return 创建的聊天室
     */
    ChatRoom createChatRoom(Long userId, Long playmateId, Long orderId);

    /**
     * 获取聊天室
     * @param userId 用户ID
     * @param playmateId 陪玩ID
     * @return 聊天室信息
     */
    ChatRoom getChatRoom(Long userId, Long playmateId);

    /**
     * 获取聊天室消息列表
     * @param roomId 聊天室ID
     * @return 消息列表
     */
    List<ChatMessage> getMessages(Long roomId);

    /**
     * 发送消息
     * @param message 消息信息
     * @return 发送的消息
     */
    ChatMessage sendMessage(ChatMessage message);
}
