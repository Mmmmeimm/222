package com.gamehub.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.common.Result;
import com.gamehub.entity.GameCategory;
import com.gamehub.entity.GameDetail;
import com.gamehub.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 游戏控制器
 * 提供游戏分类管理、游戏列表查询、游戏详情获取和游戏管理等功能
 */
@RestController
@RequestMapping("/api/games")
public class GameController {

    @Autowired
    private GameService gameService;

    /**
     * 获取所有游戏分类
     * @return 游戏分类列表
     */
    @GetMapping("/categories")
    public Result<List<GameCategory>> getCategories() {
        List<GameCategory> categories = gameService.getAllCategories();
        return Result.success(categories);
    }

    /**
     * 添加游戏分类
     * @param category 游戏分类信息
     * @return 添加后的游戏分类
     */
    @PostMapping("/categories")
    public Result<GameCategory> addCategory(@RequestBody GameCategory category) {
        GameCategory saved = gameService.saveCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新游戏分类
     * @param id 游戏分类ID
     * @param category 更新后的游戏分类信息
     * @return 更新后的游戏分类
     */
    @PutMapping("/categories/{id}")
    public Result<GameCategory> updateCategory(@PathVariable Long id, @RequestBody GameCategory category) {
        category.setId(id);
        GameCategory updated = gameService.saveCategory(category);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除游戏分类
     * @param id 游戏分类ID
     * @return 操作结果
     */
    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        gameService.deleteCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 分页获取游戏列表
     * @param page 页码，默认1
     * @param size 每页大小，默认10
     * @param categoryId 游戏分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的游戏列表
     */
    @GetMapping
    public Result<IPage<GameDetail>> getGames(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        IPage<GameDetail> games = gameService.getGamesByPage(page, size, categoryId, keyword);
        return Result.success(games);
    }

    /**
     * 获取游戏详情
     * @param id 游戏ID
     * @return 游戏详情
     */
    @GetMapping("/{id}")
    public Result<GameDetail> getGame(@PathVariable Long id) {
        GameDetail game = gameService.getGameById(id);
        return Result.success(game);
    }

    /**
     * 添加游戏
     * @param game 游戏信息
     * @return 添加后的游戏
     */
    @PostMapping
    public Result<GameDetail> addGame(@RequestBody GameDetail game) {
        GameDetail saved = gameService.saveGame(game);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新游戏信息
     * @param id 游戏ID
     * @param game 更新后的游戏信息
     * @return 更新后的游戏
     */
    @PutMapping("/{id}")
    public Result<GameDetail> updateGame(@PathVariable Long id, @RequestBody GameDetail game) {
        game.setId(id);
        GameDetail updated = gameService.saveGame(game);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除游戏
     * @param id 游戏ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
        return Result.successWithMessage("删除成功");
    }
}
