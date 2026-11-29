package com.ite.crudpracticejavanotepad.exception;

import com.ite.crudpracticejavanotepad.pojo.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<Void> handler(Exception e){

        return Result.fail(e.getMessage(), null);

    }

}
