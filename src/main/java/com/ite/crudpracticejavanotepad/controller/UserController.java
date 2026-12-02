package com.ite.crudpracticejavanotepad.controller;

import com.ite.crudpracticejavanotepad.common.Result;
import com.ite.crudpracticejavanotepad.dto.UserLoginDTO;
import com.ite.crudpracticejavanotepad.dto.UserRegisterDTO;
import com.ite.crudpracticejavanotepad.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    //用户注册
    @PostMapping("/register")
    public Result<Void> register(@RequestBody UserRegisterDTO userRegisterDTO){

        userService.register(userRegisterDTO);

        return Result.success();
    }

    //用户登录
    @PostMapping("/login")
    public Result<String> login (@RequestBody UserLoginDTO userLoginDTO, HttpSession session ){
        

        return Result.success("登录成功",userService.login(userLoginDTO,session).getNickname());

    }
    //用户登出
    @PostMapping("/logout")
    public Result<String> logout(HttpSession session){
        session.invalidate();
        return Result.success();
    }
}
