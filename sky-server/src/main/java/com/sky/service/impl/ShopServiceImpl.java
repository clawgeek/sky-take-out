package com.sky.service.impl;

import com.sky.constant.RedisKeyConstant;
import com.sky.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShopServiceImpl implements ShopService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public void setStatus(Integer status) {
        stringRedisTemplate.opsForValue().set(RedisKeyConstant.SHOP_STATUS_KEY, String.valueOf(status));
    }

    public Integer getStatus() {
        String status = stringRedisTemplate.opsForValue().get(RedisKeyConstant.SHOP_STATUS_KEY);
        //默认营业中
        return status == null ? 1 : Integer.valueOf(status);
    }
}
