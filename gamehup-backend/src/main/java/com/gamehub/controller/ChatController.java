package com.gamehub.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gamehub.common.Result;
import com.gamehub.entity.ChatMessage;
import com.gamehub.entity.ChatRoom;
import com.gamehub.entity.Playmate;
import com.gamehub.entity.User;
import com.gamehub.service.ChatMessageService;
import com.gamehub.service.ChatRoomService;
import com.gamehub.service.PlaymateService;
import com.gamehub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 聊天控制器
 * 提供聊天室创建、聊天室列表获取、消息获取和发送等聊天相关功能
 */
@RestController
@RequestMapping("/api/chats")
public class ChatController {

    @Autowired
    private ChatRoomService chatRoomService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private UserService userService;

    @Autowired
    private PlaymateService playmateService;

    /**
     * 创建或获取聊天室
     * @param params 包含用户ID和对方用户ID的参数
     * @return 聊天室信息
     */
    @PostMapping("/room")
    public Result<ChatRoom> createOrGetRoom(@RequestBody Map<String, Long> params) {
        try {
            Long userId = params.get("userId");
            Long otherUserId = params.get("otherUserId");
            
            System.out.println("创建聊天室请求: userId=" + userId + ", otherUserId=" + otherUserId);

            if (userId == null || otherUserId == null) {
                return Result.error("用户ID不能为空");
            }

            LambdaQueryWrapper<ChatRoom> wrapper = new LambdaQueryWrapper<>();
            wrapper.and(w -> w
                    .eq(ChatRoom::getUserId, userId).eq(ChatRoom::getPlaymateId, otherUserId)
                    .or()
                    .eq(ChatRoom::getUserId, otherUserId).eq(ChatRoom::getPlaymateId, userId));
            ChatRoom room = chatRoomService.getOne(wrapper);

            if (room == null) {
                room = new ChatRoom();
                room.setUserId(userId);
                room.setPlaymateId(otherUserId);
                room.setCreatedAt(LocalDateTime.now());
                chatRoomService.save(room);
                System.out.println("创建新聊天室成功: roomId=" + room.getId());
            } else {
                System.out.println("找到已存在的聊天室: roomId=" + room.getId());
            }

            return Result.success(room);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("创建聊天室失败: " + e.getMessage());
        }
    }

    /**
     * 获取用户的聊天室列表
     * @param userId 用户ID
     * @return 包含聊天室、对方用户和最后一条消息的聊天室列表
     */
    @GetMapping("/rooms/{userId}")
    public Result<List<Map<String, Object>>> getChatRooms(@PathVariable Long userId) {
        try {
            System.out.println("获取聊天室列表: userId=" + userId);
            
            LambdaQueryWrapper<ChatRoom> wrapper = new LambdaQueryWrapper<>();
            
            Playmate playmate = playmateService.getPlaymateByUserId(userId);
            System.out.println("查询到的陪玩信息: " + (playmate != null ? "是陪玩, playmateId=" + playmate.getId() : "不是陪玩"));
            
            if (playmate != null) {
                Long playmateId = playmate.getId();
                wrapper.and(w -> w.eq(ChatRoom::getPlaymateId, playmateId).or().eq(ChatRoom::getUserId, userId));
                System.out.println("查询条件: playmateId=" + playmateId + " OR userId=" + userId);
            } else {
                wrapper.eq(ChatRoom::getUserId, userId);
                System.out.println("查询条件: userId=" + userId);
            }
            
            wrapper.orderByDesc(ChatRoom::getCreatedAt);
            List<ChatRoom> rooms = chatRoomService.list(wrapper);
            System.out.println("查询到的聊天室数量: " + rooms.size());

            List<Map<String, Object>> result = rooms.stream().map(room -> {
                Long otherUserId = null;
                User otherUser = null;
                
                try {
                    if (room.getUserId().equals(userId)) {
                        Playmate pm = playmateService.getPlaymateById(room.getPlaymateId());
                        otherUserId = pm != null ? pm.getUserId() : room.getPlaymateId();
                        System.out.println("对方是陪玩: playmateId=" + room.getPlaymateId() + ", userId=" + otherUserId);
                    } else {
                        otherUserId = room.getUserId();
                        System.out.println("对方是普通用户: userId=" + otherUserId);
                    }
                    
                    if (otherUserId != null) {
                        otherUser = userService.getById(otherUserId);
                    }
                    
                    ChatMessage lastMessage = null;
                    try {
                        LambdaQueryWrapper<ChatMessage> msgWrapper = new LambdaQueryWrapper<>();
                        msgWrapper.eq(ChatMessage::getRoomId, room.getId());
                        msgWrapper.orderByDesc(ChatMessage::getCreatedAt);
                        msgWrapper.last("LIMIT 1");
                        lastMessage = chatMessageService.getOne(msgWrapper);
                    } catch (Exception e) {
                        System.out.println("获取最后一条消息时出错: " + e.getMessage());
                    }

                    Map<String, Object> map = Map.of(
                        "room", room,
                        "otherUser", otherUser != null ? otherUser : "",
                        "lastMessage", lastMessage != null ? lastMessage : ""
                    );
                    return map;
                } catch (Exception e) {
                    System.out.println("处理聊天室时出错: " + e.getMessage());
                    e.printStackTrace();
                    Map<String, Object> map = Map.of(
                        "room", room,
                        "otherUser", "",
                        "lastMessage", ""
                    );
                    return map;
                }
            }).collect(Collectors.toList());

            System.out.println("返回的聊天室数量: " + result.size());
            return Result.success(result);
        } catch (Exception e) {
            System.out.println("获取聊天室列表时出错: " + e.getMessage());
            e.printStackTrace();
            return Result.error("获取聊天室列表失败: " + e.getMessage());
        }
    }

    /**
     * 获取指定聊天室的消息列表
     * @param roomId 聊天室ID
     * @return 包含消息和发送者信息的消息列表
     */
    @GetMapping("/room/{roomId}/messages")
    public Result<List<Map<String, Object>>> getMessages(@PathVariable Long roomId) {
        LambdaQueryWrapper<ChatMessage> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ChatMessage::getRoomId, roomId);
        wrapper.orderByAsc(ChatMessage::getCreatedAt);
        List<ChatMessage> messages = chatMessageService.list(wrapper);

        List<Map<String, Object>> result = messages.stream().map(msg -> {
            User sender = userService.getById(msg.getSenderId());
            Map<String, Object> map = Map.of(
                "message", msg,
                "sender", sender
            );
            return map;
        }).collect(Collectors.toList());

        return Result.success(result);
    }

    /**
     * 发送消息
     * @param params 包含聊天室ID、发送者ID和消息内容的参数
     * @return 发送的消息
     */
    @PostMapping("/message")
    public Result<ChatMessage> sendMessage(@RequestBody Map<String, Object> params) {
        Long roomId = Long.valueOf(params.get("roomId").toString());
        Long senderId = Long.valueOf(params.get("senderId").toString());
        String content = params.get("content").toString();

        ChatMessage message = new ChatMessage();
        message.setRoomId(roomId);
        message.setSenderId(senderId);
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());

        chatMessageService.save(message);

        return Result.success(message);
    }
}
