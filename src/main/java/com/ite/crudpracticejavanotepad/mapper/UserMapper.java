package com.ite.crudpracticejavanotepad.mapper;

import com.ite.crudpracticejavanotepad.pojo.User;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Date;

@Mapper
public interface UserMapper {
    void register(String nickname, String sex, Date birthday, String username, String password, LocalDateTime createTime, LocalDateTime changeTime);
    User findByUsername(String username);
}
