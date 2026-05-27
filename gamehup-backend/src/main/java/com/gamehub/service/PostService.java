package com.gamehub.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.entity.Comment;
import com.gamehub.entity.PostCategory;
import com.gamehub.entity.PostDetail;

import java.util.List;

/**
 * 帖子服务接口
 * 提供帖子分类管理、帖子管理、点赞收藏和评论管理等功能
 */
public interface PostService {
    /**
     * 获取所有帖子分类
     * @return 帖子分类列表
     */
    List<PostCategory> getAllCategories();

    /**
     * 根据ID获取帖子分类
     * @param id 帖子分类ID
     * @return 帖子分类信息
     */
    PostCategory getCategoryById(Long id);

    /**
     * 保存或更新帖子分类
     * @param category 帖子分类信息
     * @return 保存后的帖子分类
     */
    PostCategory saveCategory(PostCategory category);

    /**
     * 删除帖子分类
     * @param id 帖子分类ID
     */
    void deleteCategory(Long id);

    /**
     * 分页获取帖子列表
     * @param page 页码
     * @param size 每页大小
     * @param categoryId 帖子分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的帖子列表
     */
    IPage<PostDetail> getPostsByPage(int page, int size, Long categoryId, String keyword);

    /**
     * 根据ID获取帖子详情
     * @param id 帖子ID
     * @return 帖子详情
     */
    PostDetail getPostById(Long id);

    /**
     * 保存或更新帖子
     * @param post 帖子信息
     * @return 保存后的帖子
     */
    PostDetail savePost(PostDetail post);

    /**
     * 删除帖子
     * @param id 帖子ID
     */
    void deletePost(Long id);

    /**
     * 点赞帖子
     * @param postId 帖子ID
     * @param userId 用户ID
     */
    void likePost(Long postId, Long userId);

    /**
     * 检查是否已点赞
     * @param postId 帖子ID
     * @param userId 用户ID
     * @return 是否已点赞
     */
    boolean isPostLiked(Long postId, Long userId);

    /**
     * 收藏帖子
     * @param postId 帖子ID
     * @param userId 用户ID
     */
    void favoritePost(Long postId, Long userId);

    /**
     * 检查是否已收藏
     * @param postId 帖子ID
     * @param userId 用户ID
     * @return 是否已收藏
     */
    boolean isPostFavorited(Long postId, Long userId);

    /**
     * 获取帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    List<Comment> getCommentsByPostId(Long postId);

    /**
     * 保存评论
     * @param comment 评论信息
     * @return 保存后的评论
     */
    Comment saveComment(Comment comment);

    /**
     * 删除评论
     * @param id 评论ID
     */
    void deleteComment(Long id);

    /**
     * 获取用户发布的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    List<PostDetail> getPostsByUserId(Long userId);

    /**
     * 获取用户点赞的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    List<Object> getLikesByUserId(Long userId);

    /**
     * 获取用户收藏的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    List<Object> getCollectionsByUserId(Long userId);

    /**
     * 批量获取帖子
     * @param ids 帖子ID列表
     * @return 帖子列表
     */
    List<PostDetail> getPostsByIds(List<Long> ids);
}
