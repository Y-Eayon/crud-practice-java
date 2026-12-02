package com.ite.crudpracticejavanotepad.exception;

import com.ite.crudpracticejavanotepad.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handler(Exception e){

        log.error("未捕获异常",e);
        return Result.fail("500",e.getMessage(), null);

    }

    @ExceptionHandler(NotLoginException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result<Void> handler(NotLoginException e){
        log.error("未登录异常",e);
        return Result.fail("401", "未登录异常", null);
    }
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Result<Void> handler(NoResourceFoundException e) {

        log.error("无对应资源异常",e);
        return Result.fail("404", "接口不存在" , null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handler(HttpMessageNotReadableException e) {
        log.error("请求体格式异常",e);
        return Result.fail("400", "请求体格式错误", null);
    }
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handler(BusinessException e) {
        log.error("业务异常",e);
        return Result.fail("400", "业务异常", null);
    }

}
