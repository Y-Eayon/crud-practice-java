package com.ite.javanotepad.service.Impl;

import com.ite.javanotepad.dto.UserLoginDTO;
import com.ite.javanotepad.dto.UserRegisterDTO;
import com.ite.javanotepad.entity.User;
import com.ite.javanotepad.exception.BusinessException;
import com.ite.javanotepad.mapper.UserMapper;
import com.ite.javanotepad.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public void register(UserRegisterDTO userRegisterDTO) {

        //昵称长度限制
        if (!StringUtils.hasText(userRegisterDTO.getNickname()) || userRegisterDTO.getNickname().length() > 6) {
            throw new BusinessException("昵称长度不合法");
        }
        //性别限制
        if (!Objects.equals(userRegisterDTO.getSex(), "男") && !Objects.equals(userRegisterDTO.getSex(), "女")) {
            throw new BusinessException("性别不合法");
        }
        //用户名限制
        if (userRegisterDTO.getUsername()==null || !userRegisterDTO.getUsername().matches("^[a-zA-Z0-9_]{4,16}$")) {
            throw new BusinessException("用户名格式错误");
        }
        User byUsername = userMapper.findByUsername(userRegisterDTO.getUsername());
        if (byUsername != null) {
            throw new BusinessException("用户名已存在");
        }
        //密码限制与修改
        if (userRegisterDTO.getPassword() == null || !userRegisterDTO.getPassword().matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z0-9_]{6,16}$")) {
            throw new BusinessException("密码格式错误");
        }


        User user = new User();
        user.setNickname(userRegisterDTO.getNickname());
        user.setSex(userRegisterDTO.getSex());
        user.setBirthday(userRegisterDTO.getBirthday());
        user.setUsername(userRegisterDTO.getUsername());
        user.setPassword(passwordEncoder.encode(userRegisterDTO.getPassword()));
        user.setCreateTime(LocalDateTime.now());
        user.setChangeTime(LocalDateTime.now());

        userMapper.register(user);
        log.info("注册成功，userId={},username={}",
                user.getId(), user.getUsername());
    }

    @Override
    public User login(UserLoginDTO userLoginDTO, HttpSession session) {


        //用户名限制
        if (userLoginDTO.getUsername() == null || userLoginDTO.getPassword() == null) {
            throw new BusinessException("用户名或密码不能为空");
        }

        User user = userMapper.findByUsername(userLoginDTO.getUsername());

        if (user == null) {
            throw new BusinessException("用户名不存在或密码错误");
        }

        //密码限制

        if (!passwordEncoder.matches(userLoginDTO.getPassword(), user.getPassword())) {
            throw new BusinessException("用户名不存在或密码错误");
        }

        session.setAttribute("UID", user.getId());

        log.info("登录成功,userId={},username={}",
                user.getId(), user.getUsername());
        return user;

    }

    @Override
    public User me(Long userId) {
        return userMapper.findByUserId(userId);
    }
}
