package com.ite.crudpracticejavanotepad.pojo;


import java.util.ArrayList;

public class Result<T> {
    private String status;//0成功，1失败
    private String message;
    private T result;

    public Result() {
    }

    public Result(String status, String message, T result) {
        this.status = status;
        this.message = message;
        this.result = result;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "Result{" +
                "status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", result=" + result +
                '}';
    }


    //失败且固定返回且不带返回数据
    public static <T> Result<T> fail(){
        
        Result<T> fail =  new Result<T>();
        fail.setStatus("1");
        fail.setMessage("操作失败");

        return fail;
    }

    //失败且不固定返回且带返回数据
    public static <T> Result<T> fail(String message,T result){

        Result<T> fail =  new Result<T>();
        fail.setStatus("1");
        fail.setMessage(message);
        fail.setResult(result);

        return fail;
    }

    //成功且固定返回且不带返回数据
    public static <T> Result<T> success(){

        Result<T> seccess =  new Result<T>();

        seccess.setStatus("0");
        seccess.setMessage("操作成功");

        return seccess;
    }

    //成功且不固定返回且带返回数据
    public static <T> Result<T> success(String message,T result){

        Result<T> seccess =  new Result<T>();

        seccess.setStatus("0");
        seccess.setMessage(message);
        seccess.setResult(result);

        return seccess;
    }

}
