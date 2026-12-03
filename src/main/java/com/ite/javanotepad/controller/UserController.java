package com.ite.javanotepad.controller;

import com.ite.javanotepad.common.Result;
import com.ite.javanotepad.dto.UserLoginDTO;
import com.ite.javanotepad.dto.UserRegisterDTO;
import com.ite.javanotepad.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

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
    public Result<Void> logout(HttpSession session){
        session.invalidate();
        return Result.success();
    }

    //用户信息
    //必要性是前端拿到cookie刷新后就无法获取到自身是否登录的状态。
    //访问需要登录的页面时，走这个端口获取到用户的信息来确认是否登录
    //登录就继续访问未登录就返回登录。
    @GetMapping
    public Result<String> me(@SessionAttribute("UID") Long userId){

        return Result.success("登录成功",userService.me(userId).getNickname());

    }
}
