package com.ite.crudpracticejavanotepad.service.Impl;

import com.ite.crudpracticejavanotepad.mapper.UserMapper;
import com.ite.crudpracticejavanotepad.pojo.User;
import com.ite.crudpracticejavanotepad.pojo.UserDTO;
import com.ite.crudpracticejavanotepad.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Autowired
    UserMapper userMapper;

    @Override
    public void register(User user) {

        //昵称长度限制
        if(user.getNickname()==null||user.getNickname().length()>6){
            throw new RuntimeException("昵称长度不合法");
        }
        //性别限制
        if(!Objects.equals(user.getSex(), "男") && !Objects.equals(user.getSex(), "女")){
            throw new RuntimeException("性别不合法");
        }
        //用户名限制
        if(!user.getUsername().matches("^[a-zA-Z0-9_]{4,16}$")){
            throw new RuntimeException("用户名格式错误");
        }
        if(user.getUsername().equals(userMapper.findByUsername(user.getUsername()).getUsername())){
            throw new RuntimeException("用户名已存在");
        }
        //密码限制与修改
        if(!user.getPassword().matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z0-9_]{6,16}$")){
            throw new RuntimeException("密码格式错误");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.register(user.getNickname(),user.getSex(),user.getBirthday(),user.getUsername(),user.getPassword(), LocalDateTime.now(),LocalDateTime.now());
    }

    @Override
    public User login(UserDTO userDTO) {


        //用户名限制
        if(userDTO.getUsername()==null||userDTO.getPassword()==null){
            throw new RuntimeException("用户名或密码不能为空");
        }

        User user = userMapper.findByUsername(userDTO.getUsername());

        if(user==null){
            throw new RuntimeException("用户名不存在或密码错误");
        }

        //密码限制

        if(!passwordEncoder.matches(userDTO.getPassword(),user.getPassword())){
            throw new RuntimeException("用户名不存在或密码错误");
        }

        return user;

    }
}
