package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.ChatRoom;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 聊天室 Mapper 接口
 * 提供聊天室数据访问操作
 */
@Mapper
public interface ChatRoomMapper extends BaseMapper<ChatRoom> {

    /**
     * 根据用户ID和陪玩ID查询聊天室
     * @param params 包含userId和playmateId的参数
     * @return 聊天室信息
     */
    ChatRoom selectByUserIdAndPlaymateId(@Param("params") Map<String, Long> params);

    /**
     * 根据用户ID查询聊天室列表
     * @param userId 用户ID
     * @return 聊天室列表
     */
    List<ChatRoom> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据陪玩ID查询聊天室列表
     * @param playmateId 陪玩ID
     * @return 聊天室列表
     */
    List<ChatRoom> selectByPlaymateId(@Param("playmateId") Long playmateId);
}