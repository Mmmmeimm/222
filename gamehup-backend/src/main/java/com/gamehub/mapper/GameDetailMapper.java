package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.GameDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 游戏详情 Mapper 接口
 * 提供游戏数据访问操作
 */
@Mapper
public interface GameDetailMapper extends BaseMapper<GameDetail> {

    /**
     * 根据分类ID查询游戏列表
     * @param categoryId 分类ID
     * @return 游戏列表
     */
    List<GameDetail> selectByCategoryId(@Param("categoryId") Long categoryId);

    /**
     * 根据关键词搜索游戏
     * @param keyword 关键词
     * @return 游戏列表
     */
    List<GameDetail> searchByKeyword(@Param("keyword") String keyword);
}
