package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    void register(User user);
    User findByUsername(@Param("username")String username);
}
