package com.ite.javanotepad.mapper;

import com.ite.javanotepad.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    void register(User user);
    User findByUsername(@Param("username")String username);
    User findByUserId(@Param("userId")Long userId);
}
