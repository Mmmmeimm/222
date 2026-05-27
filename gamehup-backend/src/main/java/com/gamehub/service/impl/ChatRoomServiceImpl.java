package com.gamehub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gamehub.entity.ChatRoom;
import com.gamehub.mapper.ChatRoomMapper;
import com.gamehub.service.ChatRoomService;
import org.springframework.stereotype.Service;

/**
 * 聊天室服务实现类
 * 提供聊天室的增删改查等基础功能
 */
@Service
public class ChatRoomServiceImpl extends ServiceImpl<ChatRoomMapper, ChatRoom> implements ChatRoomService {
}
