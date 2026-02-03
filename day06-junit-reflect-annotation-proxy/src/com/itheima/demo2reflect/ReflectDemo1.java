package com.itheima.demo2reflect;

public class ReflectDemo1 {
    public static void main(String[] args) throws Exception {

        //反射第一步：获取Class对象，这个类对象，就是Student类，封装了Student类中的属性和方法
        //获取Class对象方式一：类.class
        Class c1 = Student.class;

        //获取Class对象方式二：Class.forName("全类名")
        Class c2 = Class.forName("com.itheima.demo2reflect.Student");

        //获取Class对象方式三：对象.getClass()
        Student s = new Student();
        Class c3 = s.getClass();

        //指向的同一个Class对象
        System.out.println(c1 == c2);
        System.out.println(c1 == c3);
    }
}
