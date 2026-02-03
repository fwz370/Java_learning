package com.itheima.demo1exception;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        System.out.println("程序开始");
        try {
            saveAge(0);
            System.out.println("执行成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("执行失败");
        }
        System.out.println("程序结束");
    }

    public static void saveAge(int age){
        if(age<1||age>200){
            throw new itheimaAgeException("年龄不合理");
        }else {
            System.out.println(age+"岁的年龄合理");
        }
    }

}
