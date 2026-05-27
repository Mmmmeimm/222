package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.PostDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 帖子详情 Mapper 接口
 * 提供帖子数据访问操作
 */
@Mapper
public interface PostDetailMapper extends BaseMapper<PostDetail> {

    /**
     * 根据用户ID查询帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    List<PostDetail> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据分类ID查询帖子列表
     * @param categoryId 分类ID
     * @return 帖子列表
     */
    List<PostDetail> selectByCategoryId(@Param("categoryId") Long categoryId);

    /**
     * 根据关键词搜索帖子
     * @param keyword 关键词
     * @return 帖子列表
     */
    List<PostDetail> searchByKeyword(@Param("keyword") String keyword);
}
