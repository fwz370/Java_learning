package com.itheima.demo3annotation;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//自定义注解
@Target({ElementType.METHOD,ElementType.FIELD})// 指定注解的元素类型
@Retention(RetentionPolicy.RUNTIME)// 指定注解的保留策略，一直保留
public @interface MyTest {

}
