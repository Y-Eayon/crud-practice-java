package com.ite.crudpracticejavanotepad.service.Impl;

import com.ite.crudpracticejavanotepad.exception.BusinessException;
import com.ite.crudpracticejavanotepad.mapper.UserMapper;
import com.ite.crudpracticejavanotepad.entity.User;
import com.ite.crudpracticejavanotepad.dto.UserLoginDTO;
import com.ite.crudpracticejavanotepad.dto.UserRegisterDTO;
import com.ite.crudpracticejavanotepad.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
        if (userRegisterDTO.getNickname().isBlank() || userRegisterDTO.getNickname().length() > 6) {
            throw new BusinessException("昵称长度不合法");
        }
        //性别限制
        if (!Objects.equals(userRegisterDTO.getSex(), "男") && !Objects.equals(userRegisterDTO.getSex(), "女")) {
            throw new BusinessException("性别不合法");
        }
        //用户名限制
        if (userRegisterDTO.getUsername().isBlank() || !userRegisterDTO.getUsername().matches("^[a-zA-Z0-9_]{4,16}$")) {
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
}
