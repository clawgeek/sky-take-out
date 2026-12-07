package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface SetmealMapper {

    /**
     * 根据分类 id 查询套餐数量
     */
    Integer countByCategoryId(Long categoryId);

    /**
     * 新增套餐
     */
    @AutoFill(OperationType.INSERT)
    void insert(Setmeal setmeal);

    /**
     * 分页查询
     */
    List<com.sky.vo.SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 批量删除套餐
     */
    void deleteByIds(List<Long> ids);

    /**
     * 根据 id 查询套餐
     */
    Setmeal getById(Long id);

    /**
     * 根据 id 修改套餐（动态）
     */
    @AutoFill(OperationType.UPDATE)
    void update(Setmeal setmeal);

    /**
     * 条件查询套餐
     */
    List<Setmeal> list(Setmeal setmeal);

    /**
     * 条件统计
     */
    int countByMap(Map map);
}
