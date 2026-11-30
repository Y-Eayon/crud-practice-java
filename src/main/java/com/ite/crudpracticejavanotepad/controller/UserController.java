package com.ite.crudpracticejavanotepad.controller;

import com.ite.crudpracticejavanotepad.pojo.Result;
import com.ite.crudpracticejavanotepad.pojo.User;
import com.ite.crudpracticejavanotepad.pojo.UserDTO;
import com.ite.crudpracticejavanotepad.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;


    //用户注册
    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user){

        userService.register(user);

        return Result.success();
    }

    //用户登录
    @PostMapping("/login")
    public Result<String> login (@RequestBody UserDTO userDTO){

        return Result.success("登录成功",userService.login(userDTO).getNickname());

    }
}
