package com.ite.crudpracticejavanotepad.exception;

import com.ite.crudpracticejavanotepad.common.Result;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handler(Exception e){

        return Result.fail("500",e.getMessage(), null);

    }

    @ExceptionHandler(NotLoginException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result<Void> handler(NotLoginException e){
        return Result.fail("401", e.getMessage(), null);
    }
    @ExceptionHandler(NoResourceFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Result<Void> handler(NoResourceFoundException e) {
        return Result.fail("404", "接口不存在：" + e.getResourcePath(), null);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handler(HttpMessageNotReadableException e) {
        return Result.fail("400", "请求体格式错误", null);
    }
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handler(BusinessException e) {
        return Result.fail("400", e.getMessage(), null);
    }

}
