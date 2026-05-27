package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gamehub.entity.GameCategory;
import com.gamehub.entity.GameDetail;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.GameCategoryMapper;
import com.gamehub.mapper.GameDetailMapper;
import com.gamehub.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 游戏服务实现类
 * 提供游戏分类管理和游戏管理等功能
 */
@Service
public class GameServiceImpl implements GameService {

    @Autowired
    private GameCategoryMapper gameCategoryMapper;

    @Autowired
    private GameDetailMapper gameDetailMapper;

    /**
     * 获取所有游戏分类
     * @return 游戏分类列表
     */
    @Override
    public List<GameCategory> getAllCategories() {
        return gameCategoryMapper.selectList(null);
    }

    /**
     * 根据ID获取游戏分类
     * @param id 游戏分类ID
     * @return 游戏分类信息
     */
    @Override
    public GameCategory getCategoryById(Long id) {
        GameCategory category = gameCategoryMapper.selectById(id);
        if (category == null) {
            throw new ResourceNotFoundException("游戏分类不存在");
        }
        return category;
    }

    /**
     * 保存或更新游戏分类
     * @param category 游戏分类信息
     * @return 保存后的游戏分类
     */
    @Override
    public GameCategory saveCategory(GameCategory category) {
        if (category.getId() != null) {
            gameCategoryMapper.updateById(category);
        } else {
            gameCategoryMapper.insert(category);
        }
        return category;
    }

    /**
     * 删除游戏分类
     * @param id 游戏分类ID
     */
    @Override
    public void deleteCategory(Long id) {
        gameCategoryMapper.deleteById(id);
    }

    /**
     * 分页获取游戏列表
     * @param page 页码
     * @param size 每页大小
     * @param categoryId 游戏分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的游戏列表
     */
    @Override
    public IPage<GameDetail> getGamesByPage(int page, int size, Long categoryId, String keyword) {
        Page<GameDetail> pageRequest = new Page<>(page, size);
        QueryWrapper<GameDetail> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        if (categoryId != null) {
            wrapper.eq("category_id", categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like("name", keyword);
        }
        return gameDetailMapper.selectPage(pageRequest, wrapper);
    }

    /**
     * 根据ID获取游戏详情
     * @param id 游戏ID
     * @return 游戏详情
     */
    @Override
    public GameDetail getGameById(Long id) {
        GameDetail game = gameDetailMapper.selectById(id);
        if (game == null) {
            throw new ResourceNotFoundException("游戏不存在");
        }
        return game;
    }

    /**
     * 保存或更新游戏
     * @param game 游戏信息
     * @return 保存后的游戏
     */
    @Override
    public GameDetail saveGame(GameDetail game) {
        if (game.getId() != null) {
            gameDetailMapper.updateById(game);
        } else {
            gameDetailMapper.insert(game);
        }
        return game;
    }

    /**
     * 删除游戏
     * @param id 游戏ID
     */
    @Override
    public void deleteGame(Long id) {
        gameDetailMapper.deleteById(id);
    }
}
