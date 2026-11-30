package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.pojo.User;
import com.ite.crudpracticejavanotepad.pojo.UserLoginDTO;
import com.ite.crudpracticejavanotepad.pojo.UserRegisterDTO;
import jakarta.servlet.http.HttpSession;

public interface UserService {
    void register(UserRegisterDTO userRegisterDTO);

    User login(UserLoginDTO userLoginDTO, HttpSession session);
}
