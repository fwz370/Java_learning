package com.itheima.demo1thread;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

public class CreateThreadDemo3 {
    public static void main(String[] args) {
        //创建线程方式三：实现Callable接口,优点：可以通过futuretask获取线程执行结果
        //1.创建Callable接口的实现类对象
        Callable<String> mc = new MyCallable(100);
        //2.创建FutureTask对象，构造方法中传递Callable接口实现类对象
        FutureTask<String> ft = new FutureTask<>(mc);
        //3.创建Thread对象，构造方法中传递FutureTask对象
        Thread t1 = new Thread(ft);
        //4.调用start方法启动线程
        t1.start();
        //5.获取线程执行结果
        try {
            String sum = ft.get();
            System.out.println(sum);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Callable<String> mc2 = new MyCallable(50);
        FutureTask<String> ft2 = new FutureTask<>(mc2);
        Thread t2 = new Thread(ft2);
        t2.start();
        try {
            String sum = ft2.get();
            System.out.println(sum);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class MyCallable implements Callable<String> {
    private int n;
    public MyCallable(int n) {
        this.n = n;
    }
    @Override
    public String call() throws Exception {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return "子线程的和是:"+n+":"+sum;
    }
}