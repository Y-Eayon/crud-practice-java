package com.ite.crudpracticejavanotepad.pojo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private String status;//200成功，401，404，500失败
    private String message;
    private T result;


    //失败且不固定返回且带返回数据
    public static <T> Result<T> fail(String status ,String message,T result){

        Result<T> fail =  new Result<T>();
        fail.setStatus(status);
        fail.setMessage(message);
        fail.setResult(result);

        return fail;
    }

    //成功且固定返回且不带返回数据
    public static <T> Result<T> success(){

        Result<T> seccess =  new Result<T>();

        seccess.setStatus("200");
        seccess.setMessage("操作成功");

        return seccess;
    }

    //成功且不固定返回且带返回数据
    public static <T> Result<T> success(String message,T result){

        Result<T> seccess =  new Result<T>();

        seccess.setStatus("200");
        seccess.setMessage(message);
        seccess.setResult(result);

        return seccess;
    }

}
