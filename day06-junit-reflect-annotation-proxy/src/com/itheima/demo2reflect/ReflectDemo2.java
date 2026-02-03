package com.itheima.demo2reflect;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectDemo2 {


    @Test
    public void getClassInfo(){
        //获取类的信息
        //1.反射第一步获取Class对象
        Class c1 = Dog.class;
        System.out.println(c1.getName());//类的全名 com.itheima.demo2reflect.Student
        System.out.println(c1.getSimpleName());//类名Student
    }

    @Test
    public void getConstructorInfo() throws Exception {
        //获取所有构造方法信息
        Class c1 = Dog.class;
        Constructor[] cons = c1.getDeclaredConstructors();
        for (Constructor c : cons) {
            System.out.println(c.getName() + "(" + c.getParameterCount() + ")");
        }
        System.out.println("---------------------------------");
        Constructor con = c1.getDeclaredConstructor();//获取无参构造方法
        System.out.println(con.getName() + "(" + con.getParameterCount() + ")");

        System.out.println("---------------------------------");
        Constructor con2 = c1.getDeclaredConstructor(String.class,int.class);
        System.out.println(con2.getName() + "(" + con2.getParameterCount() + ")");

        //获取构造器的作用依然是用于创建对象
        con.setAccessible(true);//暴力反射.忽略访问权限修饰符
        Dog d1 = (Dog) con.newInstance();
        System.out.println(d1);

        Dog d2 = (Dog) con2.newInstance("小黑",1);
        System.out.println(d2);

    }

    @Test
    public void getFieldInfo() throws Exception {
        //获取所有属性信息
        Class c1 = Dog.class;
        Field[] declaredFields = c1.getDeclaredFields();
        for (Field f : declaredFields) {
            System.out.println(f.getName() + ":" + f.getType());
        }
        System.out.println("---------------------------------");
        //获取单个属性
        Field f1 = c1.getDeclaredField("hobby");
        System.out.println(f1.getName() + ":" + f1.getType());
        System.out.println("---------------------------------");

        //获取属性的作用是设置属性值
        Dog d1 = new Dog("泰迪",3);
        f1.setAccessible(true);//暴力反射.忽略访问权限修饰符
        f1.set(d1,"吃");
        System.out.println(d1);

    }

    @Test
    public void getMethodInfo() throws Exception {
        //获取所有方法信息
        Class c1 = Dog.class;
        Method[] methods = c1.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println(m.getName() + "(" + m.getParameterCount() + ")");
        }
        //获取单个方法信息
        System.out.println("---------------------------------");
        Method m1 = c1.getDeclaredMethod("eat");
        System.out.println(m1.getName() + "(" + m1.getParameterCount() + ")");
        Method m2 = c1.getDeclaredMethod("eat", String.class);
        System.out.println(m2.getName() + "(" + m2.getParameterCount() + ")");

        //获取方法的作用是调用方法
        Dog d = new Dog("泰迪",3);
        //方法调用对象，关系反转，对象关系被反转了，这就是反射的特性
        m1.invoke(d);
        m2.setAccessible(true);
        System.out.println(m2.invoke(d,"泰迪"));

    }
}
