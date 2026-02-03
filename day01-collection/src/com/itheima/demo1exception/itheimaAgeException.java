package com.itheima.demo1exception;

//自定义运行时异常
public class itheimaAgeException extends RuntimeException{
    public itheimaAgeException(){
    }

    public itheimaAgeException(String message){
        super(message);
    }
}
