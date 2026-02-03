package com.itheima.demo1thread;

public class CreateThreadDemo2 {
    public static void main(String[] args) {
        //创建线程方式二：实现Runnable接口
        Runnable mr = new MyRunnable();
        Thread t1 = new Thread(mr);
        t1.start();

        for (int i = 0; i < 5; i++) {
            System.out.println("主线程：" + i);
        }
    }
}

class MyRunnable implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("线程1：" + i);
        }
    }
}