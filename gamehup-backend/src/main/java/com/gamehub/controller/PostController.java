package com.gamehub.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gamehub.common.Result;
import com.gamehub.entity.Comment;
import com.gamehub.entity.PostCategory;
import com.gamehub.entity.PostDetail;
import com.gamehub.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 帖子控制器
 * 提供帖子分类管理、帖子列表查询、帖子详情获取、帖子点赞收藏和评论管理等功能
 */
@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    /**
     * 获取所有帖子分类
     * @return 帖子分类列表
     */
    @GetMapping("/categories")
    public Result<List<PostCategory>> getCategories() {
        List<PostCategory> categories = postService.getAllCategories();
        return Result.success(categories);
    }

    /**
     * 添加帖子分类
     * @param category 帖子分类信息
     * @return 添加后的帖子分类
     */
    @PostMapping("/categories")
    public Result<PostCategory> addCategory(@RequestBody PostCategory category) {
        PostCategory saved = postService.saveCategory(category);
        return Result.success("添加成功", saved);
    }

    /**
     * 更新帖子分类
     * @param id 帖子分类ID
     * @param category 更新后的帖子分类信息
     * @return 更新后的帖子分类
     */
    @PutMapping("/categories/{id}")
    public Result<PostCategory> updateCategory(@PathVariable Long id, @RequestBody PostCategory category) {
        category.setId(id);
        PostCategory updated = postService.saveCategory(category);
        return Result.success("更新成功", updated);
    }

    /**
     * 删除帖子分类
     * @param id 帖子分类ID
     * @return 操作结果
     */
    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        postService.deleteCategory(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 分页获取帖子列表
     * @param page 页码，默认1
     * @param size 每页大小，默认10
     * @param categoryId 帖子分类ID，可选
     * @param keyword 搜索关键词，可选
     * @return 分页的帖子列表
     */
    @GetMapping
    public Result<IPage<PostDetail>> getPosts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        IPage<PostDetail> posts = postService.getPostsByPage(page, size, categoryId, keyword);
        return Result.success(posts);
    }

    /**
     * 获取帖子详情
     * @param id 帖子ID
     * @return 帖子详情
     */
    @GetMapping("/{id}")
    public Result<PostDetail> getPost(@PathVariable Long id) {
        PostDetail post = postService.getPostById(id);
        return Result.success(post);
    }

    /**
     * 发布帖子
     * @param post 帖子信息
     * @return 发布后的帖子
     */
    @PostMapping
    public Result<PostDetail> addPost(@RequestBody PostDetail post) {
        PostDetail saved = postService.savePost(post);
        return Result.success("发布成功", saved);
    }

    /**
     * 更新帖子信息
     * @param id 帖子ID
     * @param post 更新后的帖子信息
     * @return 更新后的帖子
     */
    @PutMapping("/{id}")
    public Result<PostDetail> updatePost(@PathVariable Long id, @RequestBody PostDetail post) {
        post.setId(id);
        PostDetail updated = postService.savePost(post);
        return Result.success("更新成功", updated);
    }

    /**
     * 更新帖子分类
     * @param id 帖子ID
     * @param categoryId 新的分类ID
     * @return 更新后的帖子
     */
    @PutMapping("/{id}/category")
    public Result<PostDetail> updatePostCategory(@PathVariable Long id, @RequestParam Long categoryId) {
        PostDetail post = postService.getPostById(id);
        post.setCategoryId(categoryId);
        PostDetail updated = postService.savePost(post);
        return Result.success("分类已更新", updated);
    }

    /**
     * 删除帖子
     * @param id 帖子ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public Result<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 点赞帖子
     * @param id 帖子ID
     * @param userId 用户ID
     * @return 操作结果
     */
    @PostMapping("/{id}/like")
    public Result<Void> likePost(@PathVariable Long id, @RequestParam Long userId) {
        postService.likePost(id, userId);
        return Result.successWithMessage("操作成功");
    }

    /**
     * 检查点赞状态
     * @param id 帖子ID
     * @param userId 用户ID
     * @return 是否已点赞
     */
    @GetMapping("/{id}/like/status")
    public Result<Boolean> checkLikeStatus(@PathVariable Long id, @RequestParam Long userId) {
        boolean liked = postService.isPostLiked(id, userId);
        return Result.success(liked);
    }

    /**
     * 收藏帖子
     * @param id 帖子ID
     * @param userId 用户ID
     * @return 操作结果
     */
    @PostMapping("/{id}/favorite")
    public Result<Void> favoritePost(@PathVariable Long id, @RequestParam Long userId) {
        postService.favoritePost(id, userId);
        return Result.successWithMessage("操作成功");
    }

    /**
     * 检查收藏状态
     * @param id 帖子ID
     * @param userId 用户ID
     * @return 是否已收藏
     */
    @GetMapping("/{id}/favorite/status")
    public Result<Boolean> checkFavoriteStatus(@PathVariable Long id, @RequestParam Long userId) {
        boolean favorited = postService.isPostFavorited(id, userId);
        return Result.success(favorited);
    }

    /**
     * 获取当前用户的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @GetMapping("/my")
    public Result<List<PostDetail>> getMyPosts(@RequestParam Long userId) {
        List<PostDetail> posts = postService.getPostsByUserId(userId);
        return Result.success(posts);
    }

    /**
     * 获取帖子评论列表
     * @param id 帖子ID
     * @return 评论列表
     */
    @GetMapping("/{id}/comments")
    public Result<List<Comment>> getComments(@PathVariable Long id) {
        List<Comment> comments = postService.getCommentsByPostId(id);
        return Result.success(comments);
    }

    /**
     * 添加评论
     * @param id 帖子ID
     * @param comment 评论信息
     * @return 添加后的评论
     */
    @PostMapping("/{id}/comments")
    public Result<Comment> addComment(@PathVariable Long id, @RequestBody Comment comment) {
        comment.setPostId(id);
        Comment saved = postService.saveComment(comment);
        return Result.success("评论成功", saved);
    }

    /**
     * 删除评论
     * @param id 评论ID
     * @return 操作结果
     */
    @DeleteMapping("/comments/{id}")
    public Result<Void> deleteComment(@PathVariable Long id) {
        postService.deleteComment(id);
        return Result.successWithMessage("删除成功");
    }

    /**
     * 获取用户发布的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @GetMapping("/user/{userId}")
    public Result<List<PostDetail>> getPostsByUser(@PathVariable Long userId) {
        List<PostDetail> posts = postService.getPostsByUserId(userId);
        return Result.success(posts);
    }

    /**
     * 获取用户点赞的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @GetMapping("/likes/user/{userId}")
    public Result<List<Object>> getLikesByUser(@PathVariable Long userId) {
        List<Object> likes = postService.getLikesByUserId(userId);
        return Result.success(likes);
    }

    /**
     * 获取用户收藏的帖子列表
     * @param userId 用户ID
     * @return 帖子列表
     */
    @GetMapping("/collections/user/{userId}")
    public Result<List<Object>> getCollectionsByUser(@PathVariable Long userId) {
        List<Object> collections = postService.getCollectionsByUserId(userId);
        return Result.success(collections);
    }

    /**
     * 批量获取帖子
     * @param ids 帖子ID列表，逗号分隔
     * @return 帖子列表
     */
    @GetMapping("/batch")
    public Result<List<PostDetail>> getPostsByIds(@RequestParam String ids) {
        List<Long> idList = java.util.Arrays.stream(ids.split(","))
                .map(Long::parseLong)
                .collect(java.util.stream.Collectors.toList());
        List<PostDetail> posts = postService.getPostsByIds(idList);
        return Result.success(posts);
    }
}
