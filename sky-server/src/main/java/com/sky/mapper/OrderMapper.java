package com.sky.mapper;

import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OrderMapper {

    /**
     * 插入订单数据
     */
    void insert(Orders orders);

    /**
     * 根据订单号查询订单
     */
    Orders getByNumber(String number);

    /**
     * 修改订单信息（动态）
     */
    void update(Orders orders);

    /**
     * 订单分页查询（管理端）
     */
    List<Orders> pageQuery(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 根据 id 查询订单
     */
    Orders getById(Long id);

    /**
     * 根据订单号和用户 id 查询
     */
    Orders getByNumberAndUserId(@org.apache.ibatis.annotations.Param("number") String number,
                                @org.apache.ibatis.annotations.Param("userId") Long userId);

    /**
     * 根据状态统计数量
     */
    Integer countStatus(Integer status);

    /**
     * 根据条件统计订单数量
     */
    Integer countByMap(Map map);

    /**
     * 根据条件统计金额
     */
    Double sumByMap(Map map);

    /**
     * 查询销量前 10 的商品
     */
    List<Map> getSalesTop10(Map map);
}
