package com.itheima.demo2threadapi;

public class ThreadApiDemo1 {
    public static void main(String[] args) {
        //创建线程方式一：继承Thread类
        Thread t1 = new MyThread("线程1");
        //设置线程名称
        t1.setName("线程1");
        //调用启动线程方法
        t1.start();
        //获取线程名称（默认是Thread-索引）
        System.out.println(t1.getName());

        Thread t2 = new MyThread("线程2");
        t2.start();

        //获取当前线程（当前是主线程）名称
        Thread m= Thread.currentThread();
        System.out.println(m.getName());
    }

}

class MyThread extends Thread{

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        //线程要执行的任务
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName()+"子线程输出："+ i);
        }
    }
}