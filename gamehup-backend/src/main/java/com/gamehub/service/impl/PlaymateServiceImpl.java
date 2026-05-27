package com.gamehub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gamehub.entity.*;
import com.gamehub.exception.BusinessException;
import com.gamehub.exception.ResourceNotFoundException;
import com.gamehub.mapper.*;
import com.gamehub.service.PlaymateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 陪玩服务实现类
 * 提供陪玩分类管理、陪玩管理、陪玩申请审核、订单管理和聊天管理等功能
 */
@Service
public class PlaymateServiceImpl implements PlaymateService {

    @Autowired
    private PlaymateGameCategoryMapper gameCategoryMapper;

    @Autowired
    private PlaymateRankCategoryMapper rankCategoryMapper;

    @Autowired
    private PlaymatePriceCategoryMapper priceCategoryMapper;

    @Autowired
    private PlaymateMapper playmateMapper;

    @Autowired
    private PlaymateApplicationMapper applicationMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ChatRoomMapper chatRoomMapper;

    @Autowired
    private ChatMessageMapper chatMessageMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 获取所有陪玩游戏分类
     * @return 陪玩游戏分类列表
     */
    @Override
    public List<PlaymateGameCategory> getAllGameCategories() {
        return gameCategoryMapper.selectList(null);
    }

    /**
     * 保存或更新陪玩游戏分类
     * @param category 陪玩游戏分类信息
     * @return 保存后的陪玩游戏分类
     */
    @Override
    public PlaymateGameCategory saveGameCategory(PlaymateGameCategory category) {
        if (category.getId() != null) {
            gameCategoryMapper.updateById(category);
        } else {
            gameCategoryMapper.insert(category);
        }
        return category;
    }

    /**
     * 删除陪玩游戏分类
     * @param id 陪玩游戏分类ID
     */
    @Override
    public void deleteGameCategory(Long id) {
        gameCategoryMapper.deleteById(id);
    }

    /**
     * 根据游戏分类获取段位分类
     * @param gameCategoryId 游戏分类ID
     * @return 段位分类列表
     */
    @Override
    public List<PlaymateRankCategory> getRankCategoriesByGame(Long gameCategoryId) {
        QueryWrapper<PlaymateRankCategory> wrapper = new QueryWrapper<>();
        wrapper.eq("game_category_id", gameCategoryId);
        return rankCategoryMapper.selectList(wrapper);
    }

    /**
     * 获取所有段位分类
     * @return 段位分类列表
     */
    @Override
    public List<PlaymateRankCategory> getAllRankCategories() {
        return rankCategoryMapper.selectList(null);
    }

    /**
     * 保存或更新段位分类
     * @param category 段位分类信息
     * @return 保存后的段位分类
     */
    @Override
    public PlaymateRankCategory saveRankCategory(PlaymateRankCategory category) {
        if (category.getId() != null) {
            rankCategoryMapper.updateById(category);
        } else {
            rankCategoryMapper.insert(category);
        }
        return category;
    }

    /**
     * 删除段位分类
     * @param id 段位分类ID
     */
    @Override
    public void deleteRankCategory(Long id) {
        rankCategoryMapper.deleteById(id);
    }

    /**
     * 获取所有价格分类
     * @return 价格分类列表
     */
    @Override
    public List<PlaymatePriceCategory> getAllPriceCategories() {
        return priceCategoryMapper.selectList(null);
    }

    /**
     * 保存或更新价格分类
     * @param category 价格分类信息
     * @return 保存后的价格分类
     */
    @Override
    public PlaymatePriceCategory savePriceCategory(PlaymatePriceCategory category) {
        if (category.getId() != null) {
            priceCategoryMapper.updateById(category);
        } else {
            priceCategoryMapper.insert(category);
        }
        return category;
    }

    /**
     * 删除价格分类
     * @param id 价格分类ID
     */
    @Override
    public void deletePriceCategory(Long id) {
        priceCategoryMapper.deleteById(id);
    }

    /**
     * 分页获取陪玩列表
     * @param page 页码
     * @param size 每页大小
     * @param gameCategoryId 游戏分类ID，可选
     * @param rankCategoryId 段位分类ID，可选
     * @param priceCategoryId 价格分类ID，可选
     * @param userId 用户ID，可选
     * @return 分页的陪玩列表
     */
    @Override
    public IPage<Playmate> getPlaymatesByPage(int page, int size, Long gameCategoryId, Long rankCategoryId, Long priceCategoryId, Long userId) {
        Page<Playmate> pageRequest = new Page<>(page, size);
        QueryWrapper<Playmate> wrapper = new QueryWrapper<>();
        wrapper.eq("status", 1);
        if (gameCategoryId != null) {
            wrapper.eq("game_category_id", gameCategoryId);
        }
        if (rankCategoryId != null) {
            wrapper.eq("rank_category_id", rankCategoryId);
        }
        if (priceCategoryId != null) {
            wrapper.eq("price_category_id", priceCategoryId);
        }
        if (userId != null) {
            wrapper.eq("user_id", userId);
        }
        
        IPage<Playmate> result = playmateMapper.selectPage(pageRequest, wrapper);
        
        // 动态计算每个陪玩的已完成订单数
        for (Playmate playmate : result.getRecords()) {
            QueryWrapper<Order> orderWrapper = new QueryWrapper<>();
            orderWrapper.eq("playmate_id", playmate.getId());
            orderWrapper.eq("status", 2); // 已完成状态
            long completedOrderCount = orderMapper.selectCount(orderWrapper);
            playmate.setOrderCount((int) completedOrderCount);
        }
        
        return result;
    }

    /**
     * 根据ID获取陪玩详情
     * @param id 陪玩ID
     * @return 陪玩详情
     */
    @Override
    public Playmate getPlaymateById(Long id) {
        if (id == null) return null;
        Playmate playmate = playmateMapper.selectById(id);
        return playmate;
    }

    /**
     * 根据用户ID获取陪玩信息
     * @param userId 用户ID
     * @return 陪玩信息
     */
    @Override
    public Playmate getPlaymateByUserId(Long userId) {
        if (userId == null) return null;
        QueryWrapper<Playmate> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId);
        return playmateMapper.selectOne(wrapper);
    }

    /**
     * 保存或更新陪玩信息
     * @param playmate 陪玩信息
     * @return 保存后的陪玩
     */
    @Override
    public Playmate savePlaymate(Playmate playmate) {
        if (playmate.getId() != null) {
            playmateMapper.updateById(playmate);
        } else {
            playmateMapper.insert(playmate);
        }
        return playmate;
    }

    /**
     * 删除陪玩，同时删除相关的聊天记录、聊天室和订单
     * @param id 陪玩ID
     */
    @Override
    @Transactional
    public void deletePlaymate(Long id) {
        // 先删除相关的聊天记录
        QueryWrapper<ChatMessage> messageWrapper = new QueryWrapper<>();
        messageWrapper.inSql("room_id", "SELECT id FROM chat_room WHERE playmate_id = " + id);
        chatMessageMapper.delete(messageWrapper);
        
        // 删除相关的聊天室
        QueryWrapper<ChatRoom> roomWrapper = new QueryWrapper<>();
        roomWrapper.eq("playmate_id", id);
        chatRoomMapper.delete(roomWrapper);
        
        // 删除相关的订单
        QueryWrapper<Order> orderWrapper = new QueryWrapper<>();
        orderWrapper.eq("playmate_id", id);
        orderMapper.delete(orderWrapper);
        
        // 最后删除陪玩
        playmateMapper.deleteById(id);
    }

    /**
     * 提交陪玩申请
     * @param application 陪玩申请信息
     * @return 提交后的申请
     */
    @Override
    @Transactional
    public PlaymateApplication apply(PlaymateApplication application) {
        QueryWrapper<PlaymateApplication> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", application.getUserId());
        if (applicationMapper.exists(wrapper)) {
            throw new BusinessException("您已提交过申请");
        }
        application.setStatus(0);
        applicationMapper.insert(application);
        return application;
    }

    /**
     * 获取陪玩申请列表
     * @param status 申请状态，-1表示所有状态
     * @return 陪玩申请列表
     */
    @Override
    public List<PlaymateApplication> getApplications(int status) {
        QueryWrapper<PlaymateApplication> wrapper = new QueryWrapper<>();
        if (status >= 0) {
            wrapper.eq("status", status);
        }
        return applicationMapper.selectList(wrapper);
    }

    /**
     * 审核陪玩申请
     * @param id 申请ID
     * @param status 审核状态
     * @param note 审核备注
     */
    @Override
    @Transactional
    public void reviewApplication(Long id, int status, String note) {
        PlaymateApplication application = applicationMapper.selectById(id);
        if (application == null) {
            throw new ResourceNotFoundException("申请不存在");
        }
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

    /**
     * 创建订单
     * @param order 订单信息
     * @return 创建后的订单
     */
    @Override
    @Transactional
    public Order createOrder(Order order) {
        Playmate playmate = playmateMapper.selectById(order.getPlaymateId());
        if (playmate == null || playmate.getStatus() != 1) {
            throw new BusinessException("陪玩不存在或未上线");
        }
        order.setTotalPrice(playmate.getPricePerHour().multiply(new java.math.BigDecimal(order.getHours())));
        order.setStatus(0);
        orderMapper.insert(order);
        return order;
    }

    /**
     * 分页获取订单列表
     * @param page 页码
     * @param size 每页大小
     * @param userId 用户ID，可选
     * @param playmateId 陪玩ID，可选
     * @param status 订单状态，可选
     * @return 分页的订单列表
     */
    @Override
    public IPage<Order> getOrdersByPage(int page, int size, Long userId, Long playmateId, Integer status) {
        Page<Order> pageRequest = new Page<>(page, size);
        QueryWrapper<Order> wrapper = new QueryWrapper<>();
        if (userId != null && playmateId != null) {
            wrapper.and(w -> w.eq("user_id", userId).or().eq("playmate_id", playmateId));
        } else if (userId != null) {
            wrapper.eq("user_id", userId);
        } else if (playmateId != null) {
            wrapper.eq("playmate_id", playmateId);
        }
        if (status != null) {
            wrapper.eq("status", status);
        }
        return orderMapper.selectPage(pageRequest, wrapper);
    }

    /**
     * 更新订单状态
     * @param id 订单ID
     * @param status 新的状态值
     * @return 更新后的订单
     */
    @Override
    @Transactional
    public Order updateOrderStatus(Long id, int status) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new ResourceNotFoundException("订单不存在");
        }
        
        // 如果订单从未完成变为已完成，更新陪玩的订单计数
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

    /**
     * 创建聊天室
     * @param userId 用户ID
     * @param playmateId 陪玩ID
     * @param orderId 订单ID，可选
     * @return 创建的聊天室
     */
    @Override
    public ChatRoom createChatRoom(Long userId, Long playmateId, Long orderId) {
        QueryWrapper<ChatRoom> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("playmate_id", playmateId);
        ChatRoom room = chatRoomMapper.selectOne(wrapper);
        if (room != null) {
            return room;
        }
        ChatRoom newRoom = new ChatRoom();
        newRoom.setUserId(userId);
        newRoom.setPlaymateId(playmateId);
        newRoom.setOrderId(orderId);
        chatRoomMapper.insert(newRoom);
        return newRoom;
    }

    /**
     * 获取聊天室
     * @param userId 用户ID
     * @param playmateId 陪玩ID
     * @return 聊天室信息
     */
    @Override
    public ChatRoom getChatRoom(Long userId, Long playmateId) {
        QueryWrapper<ChatRoom> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", userId).eq("playmate_id", playmateId);
        return chatRoomMapper.selectOne(wrapper);
    }

    /**
     * 获取聊天室消息列表
     * @param roomId 聊天室ID
     * @return 消息列表
     */
    @Override
    public List<ChatMessage> getMessages(Long roomId) {
        QueryWrapper<ChatMessage> wrapper = new QueryWrapper<>();
        wrapper.eq("room_id", roomId).orderByAsc("created_at");
        return chatMessageMapper.selectList(wrapper);
    }

    /**
     * 发送消息
     * @param message 消息信息
     * @return 发送的消息
     */
    @Override
    public ChatMessage sendMessage(ChatMessage message) {
        chatMessageMapper.insert(message);
        return message;
    }
}
