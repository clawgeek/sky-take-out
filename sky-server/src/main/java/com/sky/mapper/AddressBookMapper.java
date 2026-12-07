package com.sky.mapper;

import com.sky.entity.AddressBook;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AddressBookMapper {

    /**
     * 条件查询
     */
    List<AddressBook> list(AddressBook addressBook);

    /**
     * 新增
     */
    void insert(AddressBook addressBook);

    /**
     * 根据 id 查询
     */
    AddressBook getById(Long id);

    /**
     * 根据 id 修改
     */
    void update(AddressBook addressBook);

    /**
     * 根据用户 id 将该用户所有地址改为非默认
     */
    void updateIsDefaultByUserId(AddressBook addressBook);
}
