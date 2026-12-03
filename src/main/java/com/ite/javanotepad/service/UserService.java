package com.ite.javanotepad.service;

import com.ite.javanotepad.entity.User;
import com.ite.javanotepad.dto.UserLoginDTO;
import com.ite.javanotepad.dto.UserRegisterDTO;
import jakarta.servlet.http.HttpSession;

public interface UserService {
    void register(UserRegisterDTO userRegisterDTO);

    User login(UserLoginDTO userLoginDTO, HttpSession session);

    User me(Long userId);

}
