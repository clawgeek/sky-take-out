package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {

    /**
     * 条件查询购物车
     */
    List<ShoppingCart> list(ShoppingCart shoppingCart);

    /**
     * 根据 id 修改数量
     */
    void updateNumberById(ShoppingCart shoppingCart);

    /**
     * 插入购物车数据
     */
    void insert(ShoppingCart shoppingCart);

    /**
     * 根据 id 删除
     */
    void deleteById(Long id);

    /**
     * 根据用户 id 清空购物车
     */
    void deleteByUserId(Long userId);

    /**
     * 批量插入购物车数据
     */
    void insertBatch(List<ShoppingCart> shoppingCartList);
}
