package com.gamehub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gamehub.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户 Mapper 接口
 * 提供用户数据访问操作
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息
     */
    User selectByUsername(@Param("username") String username);

    /**
     * 查询管理员数量
     * @return 管理员数量
     */
    Long selectCountByAdmin();

    /**
     * 查询陪玩用户数量
     * @return 陪玩用户数量
     */
    Long selectCountByPlaymate();
}
