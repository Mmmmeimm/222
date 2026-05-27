package com.gamehub.service;

import com.gamehub.entity.Comment;

import java.util.List;

/**
 * 评论服务接口
 */
public interface CommentService {
    /**
     * 根据用户ID获取评论列表
     * @param userId 用户ID
     * @return 评论列表
     */
    List<Comment> getCommentsByUserId(Long userId);

    /**
     * 获取用户收到的评论列表（通过订单关联）
     * @param userId 用户ID
     * @return 评论列表
     */
    List<Comment> getReceivedComments(Long userId);

    /**
     * 根据帖子ID获取评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    List<Comment> getCommentsByPostId(Long postId);

    /**
     * 保存评论
     * @param comment 评论信息
     * @return 保存的评论
     */
    Comment saveComment(Comment comment);

    /**
     * 删除评论
     * @param id 评论ID
     */
    void deleteComment(Long id);

    /**
     * 点赞评论
     * @param id 评论ID
     */
    void likeComment(Long id);
}
