package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.PostLike;
import org.apache.ibatis.annotations.Mapper;

/**
 * 帖子点赞 Mapper 接口
 */
@Mapper
public interface PostLikeMapper extends BaseMapper<PostLike> {
}
