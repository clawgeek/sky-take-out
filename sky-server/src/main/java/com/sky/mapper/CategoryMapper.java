package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    /**
     * 插入数据
     */
    @AutoFill(OperationType.INSERT)
    void insert(Category category);

    /**
     * 分页查询
     */
    List<Category> pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * 根据 id 删除
     */
    void deleteById(Long id);

    /**
     * 根据 id 修改
     */
    @AutoFill(OperationType.UPDATE)
    void update(Category category);

    /**
     * 根据类型查询分类
     */
    List<Category> list(Integer type);

    /**
     * 根据 id 查询
     */
    Category getById(Long id);
}
