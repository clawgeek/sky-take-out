package com.sky.service.impl;

import com.sky.constant.StatusConstant;
import com.sky.entity.Orders;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrderMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.WorkspaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class WorkspaceServiceImpl implements WorkspaceService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private SetmealMapper setmealMapper;

    /**
     * 今日运营数据
     */
    public BusinessDataVO getBusinessData() {
        LocalDateTime begin = LocalDateTime.now().with(LocalTime.MIN);
        LocalDateTime end = LocalDateTime.now().with(LocalTime.MAX);

        //新增用户数
        Map map = new HashMap();
        map.put("begin", begin);
        map.put("end", end);
        Integer newUsers = userMapper.countByMap(map);

        //订单总数
        Integer orderCount = orderMapper.countByMap(map);

        //有效订单数（已完成）
        map.put("status", Orders.COMPLETED);
        Integer validOrderCount = orderMapper.countByMap(map);

        //营业额
        Double turnover = orderMapper.sumByMap(map);
        turnover = turnover == null ? 0.0 : turnover;

        //订单完成率
        Double orderCompletionRate = orderCount == 0 ? 0.0 : validOrderCount.doubleValue() / orderCount;

        //平均客单价
        Double unitPrice = validOrderCount == 0 ? 0.0 : turnover / validOrderCount;

        return BusinessDataVO.builder()
                .newUsers(newUsers)
                .orderCount(orderCount)
                .validOrderCount(validOrderCount)
                .orderCompletionRate(orderCompletionRate)
                .turnover(turnover)
                .unitPrice(unitPrice)
                .build();
    }

    /**
     * 订单管理数据
     */
    public OrderOverViewVO getOrderOverView() {
        return OrderOverViewVO.builder()
                .waitingOrders(orderMapper.countStatus(Orders.TO_BE_CONFIRMED))
                .deliveredOrders(orderMapper.countStatus(Orders.CONFIRMED))
                .completedOrders(orderMapper.countStatus(Orders.COMPLETED))
                .cancelledOrders(orderMapper.countStatus(Orders.CANCELLED))
                .allOrders(orderMapper.countByMap(new HashMap()))
                .build();
    }

    /**
     * 菜品总览
     */
    public DishOverViewVO getDishOverView() {
        Map map = new HashMap();
        map.put("status", StatusConstant.ENABLE);
        Integer sold = dishMapper.countByMap(map);

        map.put("status", StatusConstant.DISABLE);
        Integer discontinued = dishMapper.countByMap(map);

        return DishOverViewVO.builder().sold(sold).discontinued(discontinued).build();
    }

    /**
     * 套餐总览
     */
    public SetmealOverViewVO getSetmealOverView() {
        Map map = new HashMap();
        map.put("status", StatusConstant.ENABLE);
        Integer sold = setmealMapper.countByMap(map);

        map.put("status", StatusConstant.DISABLE);
        Integer discontinued = setmealMapper.countByMap(map);

        return SetmealOverViewVO.builder().sold(sold).discontinued(discontinued).build();
    }
}
