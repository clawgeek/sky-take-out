package com.sky.vo;

import com.sky.entity.DishFlavor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户端菜品浏览 dto
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DishItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    //菜品名称
    private String name;

    //菜品id
    private Long id;

    //菜品价格
    private BigDecimal price;

    //商品图片
    private String image;

    //描述信息
    private String description;

    //0 停售 1 起售
    private Integer status;

    //口味
    private List<DishFlavor> flavors = new ArrayList<>();

    //分类id
    private Long categoryId;

    //份数
    private Integer copies;
}
