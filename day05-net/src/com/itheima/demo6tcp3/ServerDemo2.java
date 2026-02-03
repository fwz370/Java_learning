package com.itheima.demo6tcp3;


import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo2 {
    public static void main(String[] args) throws Exception {
        //模拟TCP通信多发多收，服务端开发，支持多个客户端开发
        System.out.println("服务端启动..");
        //1.创建一个服务器端对象，绑定端口号
        ServerSocket ss = new ServerSocket(9999);
        while (true) {
            //2.调用accept方法，获取一个数据通道对象,再交给一个独立的子线程处理
            Socket socket = ss.accept();
            System.out.println("一个客户端上线了"+socket.getInetAddress().getHostAddress());
            new ServerReader(socket).start();
        }
    }
}
