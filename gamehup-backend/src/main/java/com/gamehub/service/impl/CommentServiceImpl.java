package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.gamehub.entity.Comment;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.CommentMapper;
import com.gamehub.mapper.OrderMapper;
import com.gamehub.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 评论服务实现类
 */
@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public List<Comment> getCommentsByUserId(Long userId) {
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("created_at");
        return commentMapper.selectList(wrapper);
    }

    @Override
    public List<Comment> getReceivedComments(Long userId) {
        // 获取该用户作为陪玩的所有订单ID
        QueryWrapper<com.gamehub.entity.Order> orderWrapper = new QueryWrapper<>();
        orderWrapper.eq("playmate_id", userId);
        List<com.gamehub.entity.Order> orders = orderMapper.selectList(orderWrapper);
        
        if (orders.isEmpty()) {
            return new ArrayList<>();
        }
        
        // 获取这些订单的评价（如果有的话）
        List<Comment> receivedComments = new ArrayList<>();
        for (com.gamehub.entity.Order order : orders) {
            // 评价可能存储在订单的备注或通过 post_id 关联帖子
            // 这里简化处理，返回空列表，实际可以通过额外字段存储
        }
        
        return receivedComments;
    }

    @Override
    public List<Comment> getCommentsByPostId(Long postId) {
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId);
        wrapper.eq("parent_id", 0); // 只获取顶级评论
        wrapper.orderByAsc("created_at");
        return commentMapper.selectList(wrapper);
    }

    @Override
    public Comment saveComment(Comment comment) {
        if (comment.getUserId() == null || comment.getPostId() == null) {
            throw new IllegalArgumentException("评论信息不完整");
        }
        if (comment.getContent() == null || comment.getContent().trim().isEmpty()) {
            throw new IllegalArgumentException("评论内容不能为空");
        }
        comment.setCreatedAt(LocalDateTime.now());
        if (comment.getLikes() == null) {
            comment.setLikes(0);
        }
        if (comment.getStatus() == null) {
            comment.setStatus(1);
        }
        commentMapper.insert(comment);
        return comment;
    }

    @Override
    public void deleteComment(Long id) {
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new ResourceNotFoundException("评论不存在");
        }
        commentMapper.deleteById(id);
    }

    @Override
    public void likeComment(Long id) {
        Comment comment = commentMapper.selectById(id);
        if (comment == null) {
            throw new ResourceNotFoundException("评论不存在");
        }
        comment.setLikes(comment.getLikes() == null ? 1 : comment.getLikes() + 1);
        commentMapper.updateById(comment);
    }
}
