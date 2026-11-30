package com.ite.crudpracticejavanotepad.service;

import com.ite.crudpracticejavanotepad.pojo.User;
import com.ite.crudpracticejavanotepad.pojo.UserDTO;

public interface UserService {
    void register(User user);

    User login(UserDTO userDTO);
}
