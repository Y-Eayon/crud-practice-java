package com.ite.crudpracticejavanotepad.controller;

import com.ite.crudpracticejavanotepad.pojo.Result;
import com.ite.crudpracticejavanotepad.pojo.User;
import com.ite.crudpracticejavanotepad.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
