package com.itheima.demo1thread;

public class CreateThreadDemo1 {
    //mian方法是由主线程执行
    public static void main(String[] args) {
        //创建线程方式一：继承Thread类
        MyThread t1 = new MyThread();
        //调用启动线程方法
        t1.start();

        for (int i = 0; i < 5; i++){
            System.out.println("主线程输出"+ i);
        }

    }

}

class MyThread extends Thread{
    @Override
    public void run() {
        //线程要执行的任务
        for (int i = 0; i < 5; i++) {
            System.out.println("子线程输出"+ i);
        }
    }
}