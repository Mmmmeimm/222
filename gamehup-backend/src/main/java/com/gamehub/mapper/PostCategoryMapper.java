package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.PostCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 帖子分类 Mapper 接口
 */
@Mapper
public interface PostCategoryMapper extends BaseMapper<PostCategory> {
}
