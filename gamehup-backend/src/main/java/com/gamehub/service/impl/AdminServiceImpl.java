package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.gamehub.entity.*;
import com.gamehub.mapper.*;
import com.gamehub.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员服务实现类
 * 提供管理员相关的业务功能，包括统计数据、用户管理、游戏管理、帖子管理、陪玩管理等
 */
@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PlaymateMapper playmateMapper;

    @Autowired
    private GameDetailMapper gameDetailMapper;

    @Autowired
    private GameCategoryMapper gameCategoryMapper;

    @Autowired
    private PostDetailMapper postDetailMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private PostCategoryMapper postCategoryMapper;

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private PlaymateApplicationMapper applicationMapper;

    @Autowired
    private ChatRoomMapper chatRoomMapper;

    @Autowired
    private ChatMessageMapper chatMessageMapper;

    @Override
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        
        QueryWrapper<User> userWrapper = new QueryWrapper<>();
        stats.put("totalUsers", userMapper.selectCount(userWrapper));
        
        QueryWrapper<User> adminWrapper = new QueryWrapper<>();
        adminWrapper.eq("is_admin", 1);
        stats.put("adminCount", userMapper.selectCount(adminWrapper));
        
        stats.put("playmateCount", playmateMapper.selectCount(null));
        
        stats.put("gameCount", gameDetailMapper.selectCount(null));
        stats.put("gameCategoryCount", gameCategoryMapper.selectCount(null));
        stats.put("postCount", postDetailMapper.selectCount(null));
        stats.put("orderCount", orderMapper.selectCount(null));
        
        return stats;
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectList(null);
    }

    @Override
    public void deleteUser(Long id) {
        userMapper.deleteById(id);
    }

    @Override
    public List<GameDetail> getAllGames() {
        return gameDetailMapper.selectList(null);
    }

    @Override
    public List<GameCategory> getAllGameCategories() {
        return gameCategoryMapper.selectList(null);
    }

    @Override
    public GameCategory addGameCategory(GameCategory category) {
        gameCategoryMapper.insert(category);
        return category;
    }

    @Override
    public GameCategory updateGameCategory(Long id, GameCategory category) {
        category.setId(id);
        gameCategoryMapper.updateById(category);
        return category;
    }

    @Override
    public void deleteGameCategory(Long id) {
        gameCategoryMapper.deleteById(id);
    }

    @Override
    public GameDetail addGame(GameDetail game) {
        gameDetailMapper.insert(game);
        return game;
    }

    @Override
    public GameDetail updateGame(Long id, GameDetail game) {
        game.setId(id);
        gameDetailMapper.updateById(game);
        return game;
    }

    @Override
    public void deleteGame(Long id) {
        gameDetailMapper.deleteById(id);
    }

    @Override
    public List<PostDetail> getAllPosts() {
        return postDetailMapper.selectList(null);
    }

    @Override
    public List<PostCategory> getAllPostCategories() {
        return postCategoryMapper.selectList(null);
    }

    @Override
    public PostCategory addPostCategory(PostCategory category) {
        postCategoryMapper.insert(category);
        return category;
    }

    @Override
    public void deletePostCategory(Long id) {
        postCategoryMapper.deleteById(id);
    }

    @Override
    public PostDetail updatePostStatus(Long id, int status) {
        PostDetail post = postDetailMapper.selectById(id);
        post.setStatus(status);
        postDetailMapper.updateById(post);
        return post;
    }

    @Override
    public void deletePost(Long id) {
        postDetailMapper.deleteById(id);
    }

    @Override
    public List<Comment> getPostComments(Long postId) {
        QueryWrapper<Comment> wrapper = new QueryWrapper<>();
        wrapper.eq("post_id", postId);
        wrapper.orderByDesc("created_at");
        return commentMapper.selectList(wrapper);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentMapper.selectList(null);
    }

    @Override
    public Comment updateCommentStatus(Long id, int status) {
        Comment comment = commentMapper.selectById(id);
        comment.setStatus(status);
        commentMapper.updateById(comment);
        return comment;
    }

    @Override
    public void deleteComment(Long id) {
        commentMapper.deleteById(id);
    }

    @Override
    public List<PlaymateApplication> getPlaymateApplications(int status) {
        QueryWrapper<PlaymateApplication> wrapper = new QueryWrapper<>();
        if (status >= 0) {
            wrapper.eq("status", status);
        }
        return applicationMapper.selectList(wrapper);
    }

    @Override
    @Transactional
    public void reviewPlaymateApplication(Long id, int status, String note) {
        PlaymateApplication application = applicationMapper.selectById(id);
        application.setStatus(status);
        application.setReviewNote(note);
        applicationMapper.updateById(application);

        if (status == 1) {
            Playmate playmate = new Playmate();
            playmate.setUserId(application.getUserId());
            playmate.setGameCategoryId(application.getGameCategoryId());
            playmate.setRankCategoryId(application.getRankCategoryId());
            playmate.setPricePerHour(application.getPricePerHour());
            playmate.setBio(application.getBio());
            playmate.setStatus(1);
            playmateMapper.insert(playmate);

            User user = userMapper.selectById(application.getUserId());
            user.setIsPlaymate(1);
            userMapper.updateById(user);
        }
    }

    @Override
    public void deletePlaymateApplication(Long id) {
        applicationMapper.deleteById(id);
    }

    @Override
    public List<Playmate> getAllPlaymates() {
        return playmateMapper.selectList(null);
    }

    @Override
    public Playmate updatePlaymateStatus(Long id, int status) {
        Playmate playmate = playmateMapper.selectById(id);
        playmate.setStatus(status);
        playmateMapper.updateById(playmate);
        return playmate;
    }

    @Override
    @Transactional
    public void deletePlaymate(Long id) {
        QueryWrapper<ChatMessage> messageWrapper = new QueryWrapper<>();
        messageWrapper.inSql("room_id", "SELECT id FROM chat_room WHERE playmate_id = " + id);
        chatMessageMapper.delete(messageWrapper);
        
        QueryWrapper<ChatRoom> roomWrapper = new QueryWrapper<>();
        roomWrapper.eq("playmate_id", id);
        chatRoomMapper.delete(roomWrapper);
        
        QueryWrapper<Order> orderWrapper = new QueryWrapper<>();
        orderWrapper.eq("playmate_id", id);
        orderMapper.delete(orderWrapper);
        
        playmateMapper.deleteById(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderMapper.selectList(null);
    }

    @Override
    public Order updateOrderStatus(Long id, int status) {
        Order order = orderMapper.selectById(id);
        
        if (order.getStatus() != 2 && status == 2 && order.getPlaymateId() != null) {
            Playmate playmate = playmateMapper.selectById(order.getPlaymateId());
            if (playmate != null) {
                playmate.setOrderCount(playmate.getOrderCount() + 1);
                playmateMapper.updateById(playmate);
            }
        }
        
        order.setStatus(status);
        orderMapper.updateById(order);
        return order;
    }

    @Override
    public void deleteOrder(Long id) {
        orderMapper.deleteById(id);
    }
}