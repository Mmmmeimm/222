package com.gamehub.controller;

import com.gamehub.common.Result;
import com.gamehub.entity.Comment;
import com.gamehub.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评论控制器
 * 提供评论管理功能
 */
@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    /**
     * 获取当前用户发出的评价列表（作为买家的评价）
     * @param userId 用户ID
     * @return 评价列表
     */
    @GetMapping("/my")
    public Result<List<Comment>> getMyComments(@RequestParam Long userId) {
        List<Comment> comments = commentService.getCommentsByUserId(userId);
        return Result.success(comments);
    }

    /**
     * 获取当前用户收到的评价列表（作为陪玩收到的评价）
     * @param userId 用户ID（陪玩ID）
     * @return 评价列表
     */
    @GetMapping("/received")
    public Result<List<Comment>> getReceivedComments(@RequestParam Long userId) {
        List<Comment> comments = commentService.getReceivedComments(userId);
        return Result.success(comments);
    }

    /**
     * 获取帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    @GetMapping("/post/{postId}")
    public Result<List<Comment>> getCommentsByPost(@PathVariable Long postId) {
        List<Comment> comments = commentService.getCommentsByPostId(postId);
        return Result.success(comments);
    }

    /**
     * 添加评论
     * @param comment 评论信息
     * @return 添加的评论
     */
    @PostMapping
    public Result<Comment> addComment(@RequestBody Comment comment) {
        Comment saved = commentService.saveComment(comment);
        return Result.success("评论成功", saved);
    }

    /**
     * 删除评论
     * @param id 评论ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 点赞评论
     * @param id 评论ID
     * @return 操作结果
     */
    @PostMapping("/{id}/like")
    public Result<Void> likeComment(@PathVariable Long id) {
        commentService.likeComment(id);
        return Result.successWithMessage("点赞成功");
    }
}
