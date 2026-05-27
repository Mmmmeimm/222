package com.gamehub.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.entity.GameCategory;
import com.gamehub.entity.GameDetail;

import java.util.List;

/**
 * 游戏服务接口
 * 提供游戏分类管理和游戏管理等功能
 */
public interface GameService {
    /**
     * 获取所有游戏分类
     * @return 游戏分类列表
     */
    List<GameCategory> getAllCategories();

    /**
     * 根据ID获取游戏分类
     * @param id 游戏分类ID
     * @return 游戏分类信息
     */
    GameCategory getCategoryById(Long id);

    /**
     * 保存或更新游戏分类
     * @param category 游戏分类信息
     * @return 保存后的游戏分类
     */
    GameCategory saveCategory(GameCategory category);

    /**
     * 删除游戏分类
     * @param id 游戏分类ID
     */
    void deleteCategory(Long id);

    /**
     * 分页获取游戏列表
     * @param page 页码
     * @param size 每页大小
     * @param categoryId 游戏分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的游戏列表
     */
    IPage<GameDetail> getGamesByPage(int page, int size, Long categoryId, String keyword);

    /**
     * 根据ID获取游戏详情
     * @param id 游戏ID
     * @return 游戏详情
     */
    GameDetail getGameById(Long id);

    /**
     * 保存或更新游戏
     * @param game 游戏信息
     * @return 保存后的游戏
     */
    GameDetail saveGame(GameDetail game);

    /**
     * 删除游戏
     * @param id 游戏ID
     */
    void deleteGame(Long id);
}
