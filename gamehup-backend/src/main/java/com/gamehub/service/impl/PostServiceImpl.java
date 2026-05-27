package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gamehub.entity.Comment;
import com.gamehub.entity.PostCategory;
import com.gamehub.entity.PostDetail;
import com.gamehub.entity.PostFavorite;
import com.gamehub.entity.PostLike;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.CommentMapper;
import com.gamehub.mapper.PostCategoryMapper;
import com.gamehub.mapper.PostDetailMapper;
import com.gamehub.mapper.PostFavoriteMapper;
import com.gamehub.mapper.PostLikeMapper;
import com.gamehub.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 帖子服务实现类
 * 提供帖子分类管理、帖子管理、点赞收藏和评论管理等功能
 */
@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostCategoryMapper postCategoryMapper;

    @Autowired
    private PostDetailMapper postDetailMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private PostLikeMapper postLikeMapper;

    @Autowired
    private PostFavoriteMapper postFavoriteMapper;

    /**
     * 获取所有帖子分类
     * @return 帖子分类列表
     */
    @Override
    public List<PostCategory> getAllCategories() {
        return postCategoryMapper.selectList(null);
    }

    /**
     * 根据ID获取帖子分类
     * @param id 帖子分类ID
     * @return 帖子分类信息
     */
    @Override
    public PostCategory getCategoryById(Long id) {
        PostCategory category = postCategoryMapper.selectById(id);
        if (category == null) {
            throw new ResourceNotFoundException("帖子分类不存在");
        }
        return category;
    }

    /**
     * 保存或更新帖子分类
     * @param category 帖子分类信息
     * @return 保存后的帖子分类
     */
    @Override
    public PostCategory saveCategory(PostCategory category) {
        if (category.getId() != null) {
            postCategoryMapper.updateById(category);
        } else {
            postCategoryMapper.insert(category);
        }
        return category;
    }

    /**
     * 删除帖子分类
     * @param id 帖子分类ID
     */
    @Override
    public void deleteCategory(Long id) {
        postCategoryMapper.deleteById(id);
    }

    /**
     * 分页获取帖子列表
     * @param page 页码
     * @param size 每页大小
     * @param categoryId 帖子分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的帖子列表
     */
    @Override
    public IPage<PostDetail> getPostsByPage(int page, int size, Long categoryId, String keyword) {
        Page<PostDetail> pageRequest = new Page<>(page, size);
        QueryWrapper<PostDetail> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        if (categoryId != null) {
            wrapper.eq("category_id", categoryId);
        }
        if (keyword != null && !keyword.isEmpty()) {
            wrapper.like("title", keyword).or().like("content", keyword);
        }
        wrapper.orderByDesc("created_at");
        return postDetailMapper.selectPage(pageRequest, wrapper);
    }

    /**
     * 根据ID获取帖子详情，浏览量+1
     * @param id 帖子ID
     * @return 帖子详情
     */
    @Override
    public PostDetail getPostById(Long id) {
        PostDetail post = postDetailMapper.selectById(id);
        if (post == null) {
            throw new ResourceNotFoundException("帖子不存在");
        }
        post.setViews(post.getViews() + 1);
        postDetailMapper.updateById(post);
        return post;
    }

    /**
     * 保存或更新帖子
     * @param post 帖子信息
     * @return 保存后的帖子
     */
    @Override
    public PostDetail savePost(PostDetail post) {
        if (post.getId() != null) {
            postDetailMapper.updateById(post);
        } else {
            postDetailMapper.insert(post);
        }
        return post;
    }

    /**
     * 删除帖子
     * @param id 帖子ID
     */
    @Override
    public void deletePost(Long id) {
        postDetailMapper.deleteById(id);
    }

    /**
     * 点赞或取消点赞帖子
     * @param postId 帖子ID
     * @param userId 用户ID
     */
    @Override
    @Transactional
    public void likePost(Long postId, Long userId) {
        QueryWrapper<PostLike> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId).eq("user_id", userId);
        PostLike like = postLikeMapper.selectOne(wrapper);
        PostDetail post = postDetailMapper.selectById(postId);
        
        if (like != null) {
            postLikeMapper.deleteById(like.getId());
            post.setLikes(post.getLikes() - 1);
        } else {
            PostLike newLike = new PostLike();
            newLike.setPostId(postId);
            newLike.setUserId(userId);
            postLikeMapper.insert(newLike);
            post.setLikes(post.getLikes() + 1);
        }
        postDetailMapper.updateById(post);
    }

    /**
     * 检查是否已点赞
     * @param postId 帖子ID
     * @param userId 用户ID
     * @return 是否已点赞
     */
    @Override
    public boolean isPostLiked(Long postId, Long userId) {
        QueryWrapper<PostLike> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId).eq("user_id", userId);
        return postLikeMapper.exists(wrapper);
    }

    /**
     * 收藏或取消收藏帖子
     * @param postId 帖子ID
     * @param userId 用户ID
     */
    @Override
    @Transactional
    public void favoritePost(Long postId, Long userId) {
        QueryWrapper<PostFavorite> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId).eq("user_id", userId);
        PostFavorite favorite = postFavoriteMapper.selectOne(wrapper);
        PostDetail post = postDetailMapper.selectById(postId);
        
        if (favorite != null) {
            postFavoriteMapper.deleteById(favorite.getId());
            post.setFavorites(post.getFavorites() - 1);
        } else {
            PostFavorite newFavorite = new PostFavorite();
            newFavorite.setPostId(postId);
            newFavorite.setUserId(userId);
            postFavoriteMapper.insert(newFavorite);
            post.setFavorites(post.getFavorites() + 1);
        }
        postDetailMapper.updateById(post);
    }

    /**
     * 检查是否已收藏
     * @param postId 帖子ID
     * @param userId 用户ID
     * @return 是否已收藏
     */
    @Override
    public boolean isPostFavorited(Long postId, Long userId) {
        QueryWrapper<PostFavorite> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId).eq("user_id", userId);
        return postFavoriteMapper.exists(wrapper);
    }

    /**
     * 获取帖子的评论列表
     * @param postId 帖子ID
     * @return 评论列表
     */
    @Override
    public List<Comment> getCommentsByPostId(Long postId) {
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId).eq("status", 1).orderByAsc("created_at");
        return commentMapper.selectList(wrapper);
    }

    /**
     * 保存评论
     * @param comment 评论信息
     * @return 保存后的评论
     */
    @Override
    public Comment saveComment(Comment comment) {
        commentMapper.insert(comment);
        return comment;
    }

    /**
     * 删除评论
     * @param id 评论ID
     */
    @Override
    public void deleteComment(Long id) {
        commentMapper.deleteById(id);
    }

    /**
     * 获取用户发布的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @Override
    public List<PostDetail> getPostsByUserId(Long userId) {
        QueryWrapper<PostDetail> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("created_at");
        return postDetailMapper.selectList(wrapper);
    }

    /**
     * 获取用户点赞的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @Override
    public List<Object> getLikesByUserId(Long userId) {
        QueryWrapper<PostLike> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("created_at");
        List<PostLike> likes = postLikeMapper.selectList(wrapper);
        return likes.stream()
                .map(like -> {
                    Map<String, Object> map = new java.util.HashMap<>();
                    map.put("postId", like.getPostId());
                    map.put("createdAt", like.getCreatedAt());
                    return map;
                })
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 获取用户收藏的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @Override
    public List<Object> getCollectionsByUserId(Long userId) {
        QueryWrapper<PostFavorite> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        wrapper.orderByDesc("created_at");
        List<PostFavorite> favorites = postFavoriteMapper.selectList(wrapper);
        return favorites.stream()
                .map(favorite -> {
                    Map<String, Object> map = new java.util.HashMap<>();
                    map.put("postId", favorite.getPostId());
                    map.put("createdAt", favorite.getCreatedAt());
                    return map;
                })
                .collect(java.util.stream.Collectors.toList());
    }

    /**
     * 批量获取帖子
     * @param ids 帖子ID列表
     * @return 帖子列表
     */
    @Override
    public List<PostDetail> getPostsByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        QueryWrapper<PostDetail> wrapper = new QueryWrapper<>();
        wrapper.in("id", ids);
        return postDetailMapper.selectList(wrapper);
    }
}
