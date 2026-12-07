package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface UserMapper {

    /**
     * 根据 openid 查询用户
     */
    User getByOpenid(String openid);

    /**
     * 插入用户
     */
    void insert(User user);

    /**
     * 条件统计用户数量
     */
    Integer countByMap(Map map);
}
