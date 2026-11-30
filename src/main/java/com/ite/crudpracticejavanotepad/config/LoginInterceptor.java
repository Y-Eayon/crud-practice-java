package com.ite.crudpracticejavanotepad.config;

import com.ite.crudpracticejavanotepad.exception.NotLoginException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception{
        HttpSession session = request.getSession(false);
        Object uid = null;
        if(session!=null){
            uid = session.getAttribute("UID");
        }
        if(uid!=null){
            return true;
        }

        throw new NotLoginException("请先登录");
    }
}
