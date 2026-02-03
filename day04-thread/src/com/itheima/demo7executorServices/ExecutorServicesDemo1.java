package com.itheima.demo7executorServices;

import java.util.concurrent.*;

public class ExecutorServicesDemo1 {
    // 创建线程池对象
    //方式一：使用线程池的实现类ThreadPoolExecutor来创建线程池对象
    public static void main(String[] args) {
        ExecutorService pool = new ThreadPoolExecutor(
                3,
                5,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(3),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        //2.使用线程池执行任务，线程池对象执行Runnable接口实现类对象
        Runnable target = new MyRunnable();
        //复用线程
        pool.execute(target);//提交任务1，线程池会创建第一个线程
        pool.execute(target);//提交任务2，线程池会创建第二个线程
        pool.execute(target);//提交任务3，线程池会创建第三个线程
        pool.execute(target);//复用线程
    }
}
