package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface DishMapper {

    /**
     * 根据分类 id 查询菜品数量
     */
    Integer countByCategoryId(Long categoryId);

    /**
     * 插入菜品数据
     */
    @AutoFill(OperationType.INSERT)
    void insert(Dish dish);

    /**
     * 菜品分页查询
     */
    List<com.sky.vo.DishVO> pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 根据主键查询菜品
     */
    Dish getById(Long id);

    /**
     * 根据主键删除菜品
     */
    void deleteByIds(List<Long> ids);

    /**
     * 根据 id 动态修改菜品
     */
    @AutoFill(OperationType.UPDATE)
    void update(Dish dish);

    /**
     * 根据条件查询菜品
     */
    List<Dish> list(Dish dish);

    /**
     * 根据条件统计数量
     */
    int countByMap(Map map);
}
