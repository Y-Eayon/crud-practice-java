package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.Date;

@Mapper
public interface UserMapper {
    void register(User user);
    User findByUsername(@Param("username")String username);
}
