package com.itheima.demo2reflect;

import java.lang.reflect.Method;
import java.util.ArrayList;

public class ReflectDemo3 {
    public static void main(String[] args) throws Exception {
        //反射的基本作用
        //1.获取类的全部成分
        //2.可以破环封装性
        //3.可以绕过泛型的约束

        //特性3的模拟
        ArrayList<String> list = new ArrayList<>();
        list.add("张三");
        list.add("王五");
        System.out.println(list);

        //通过反射给集合添加数据
        Class c1 = list.getClass();//泛型擦除了
        Method m = c1.getDeclaredMethod("add", Object.class);
        m.invoke(list, 9.9);
        m.invoke(list, true);
        System.out.println(list);
    }

}
