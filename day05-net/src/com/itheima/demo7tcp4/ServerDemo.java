package com.itheima.demo7tcp4;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.*;

public class ServerDemo {
    public static void main(String[] args) throws Exception {
        //模拟B/S架构，服务端开发
        System.out.println("服务端启动..");
        //1.创建一个服务器端对象，绑定端口号
        ServerSocket ss = new ServerSocket(8080);
        //2.创建线程池
        ExecutorService pool = new ThreadPoolExecutor(3,10,
                10, TimeUnit.SECONDS,new ArrayBlockingQueue<>(100)
                ,Executors.defaultThreadFactory(),new ThreadPoolExecutor.AbortPolicy());

        while (true) {
            //3.调用accept方法，获取一个数据通道对象,再交给一个独立的子线程处理
            Socket socket = ss.accept();
            System.out.println("一个客户端上线了"+socket.getInetAddress().getHostAddress());
            //4.把这个客户端管道包装成一个任务，交给线程池处理
            pool.execute(new ServerReaderRunnable(socket));
        }
    }
}
