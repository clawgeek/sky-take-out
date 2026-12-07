package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SetmealDishMapper {

    /**
     * 根据菜品 id 查询套餐 id
     */
    List<Long> getSetmealIdsByDishIds(List<Long> dishIds);

    /**
     * 批量插入套餐与菜品关系
     */
    void insertBatch(List<SetmealDish> setmealDishes);

    /**
     * 根据套餐 id 删除关系
     */
    void deleteBySetmealId(Long setmealId);

    /**
     * 根据套餐 id 集合批量删除关系
     */
    void deleteBySetmealIds(List<Long> setmealIds);

    /**
     * 根据套餐 id 查询关系
     */
    List<SetmealDish> getBySetmealId(Long setmealId);
}
