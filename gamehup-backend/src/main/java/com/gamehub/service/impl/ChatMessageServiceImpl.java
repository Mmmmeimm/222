package com.gamehub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gamehub.entity.ChatMessage;
import com.gamehub.mapper.ChatMessageMapper;
import com.gamehub.service.ChatMessageService;
import org.springframework.stereotype.Service;

/**
 * 聊天消息服务实现类
 * 提供聊天消息的增删改查等基础功能
 */
@Service
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage> implements ChatMessageService {
}
