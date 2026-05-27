package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.GameCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 游戏分类 Mapper 接口
 */
@Mapper
public interface GameCategoryMapper extends BaseMapper<GameCategory> {
}
