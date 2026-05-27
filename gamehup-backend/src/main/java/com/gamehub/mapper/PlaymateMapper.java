package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.Playmate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 陪玩 Mapper 接口
 * 提供陪玩数据访问操作
 */
@Mapper
public interface PlaymateMapper extends BaseMapper<Playmate> {

    /**
     * 根据用户ID查询陪玩信息
     * @param userId 用户ID
     * @return 陪玩信息
     */
    Playmate selectByUserId(@Param("userId") Long userId);

    /**
     * 根据游戏分类ID查询陪玩列表
     * @param gameCategoryId 游戏分类ID
     * @return 陪玩列表
     */
    List<Playmate> selectByGameCategoryId(@Param("gameCategoryId") Long gameCategoryId);

    /**
     * 根据段位分类ID查询陪玩列表
     * @param rankCategoryId 段位分类ID
     * @return 陪玩列表
     */
    List<Playmate> selectByRankCategoryId(@Param("rankCategoryId") Long rankCategoryId);

    /**
     * 根据价格范围查询陪玩列表
     * @param minPrice 最低价格
     * @param maxPrice 最高价格
     * @return 陪玩列表
     */
    List<Playmate> selectByPriceRange(@Param("minPrice") Integer minPrice, @Param("maxPrice") Integer maxPrice);
}
