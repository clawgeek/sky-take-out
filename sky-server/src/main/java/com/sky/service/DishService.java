package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {

    /**
     * 新增菜品和对应口味
     */
    void saveWithFlavor(DishDTO dishDTO);

    /**
     * 菜品分页查询
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 批量删除菜品
     */
    void deleteBatch(List<Long> ids);

    /**
     * 根据 id 查询菜品和对应口味
     */
    DishVO getByIdWithFlavor(Long id);

    /**
     * 根据 id 修改菜品和对应口味
     */
    void updateWithFlavor(DishDTO dishDTO);

    /**
     * 条件查询菜品
     */
    List<Dish> list(Long categoryId);

    /**
     * 条件查询菜品和口味
     */
    List<DishVO> listWithFlavor(Dish dish);

    /**
     * 菜品起售停售
     */
    void startOrStop(Integer status, Long id);
}
