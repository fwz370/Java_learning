package com.itheima.demo4proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Test {
    public static void main(String[] args) {
        //目标：创建代理对象
        //1.创建被代理对象
        Star star=new Star("蔡徐坤");
        //2.为蔡徐坤创建代理对象
        StarService proxy=(StarService) Proxy.newProxyInstance(
                star.getClass().getClassLoader(), star.getClass().getInterfaces(), new InvocationHandler() {
                    @Override
                    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                        //参数一：代理对象
                        //参数二：被代理的对象的方法
                        //参数三：被代理的对象的方法参数
                        String methodName = method.getName();
                        if ("sing".equals(methodName)) {
                            System.out.println("开始代理话筒");
                        } else if ("dance".equals(methodName)) {
                            System.out.println("开始代理场地");
                        }
                        Object result = method.invoke(star, args);
                        return result;
                    }
                });
        proxy.sing("《红昭愿》");
        System.out.println(proxy.dance());
    }
}
