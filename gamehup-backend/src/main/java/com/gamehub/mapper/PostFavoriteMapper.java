package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.PostFavorite;
import org.apache.ibatis.annotations.Mapper;

/**
 * 帖子收藏 Mapper 接口
 */
@Mapper
public interface PostFavoriteMapper extends BaseMapper<PostFavorite> {
}
