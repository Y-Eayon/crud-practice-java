package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.entity.User;
import com.ite.crudpracticejavanotepad.dto.UserLoginDTO;
import com.ite.crudpracticejavanotepad.dto.UserRegisterDTO;
import jakarta.servlet.http.HttpSession;

public interface UserService {
    void register(UserRegisterDTO userRegisterDTO);

    User login(UserLoginDTO userLoginDTO, HttpSession session);
}
