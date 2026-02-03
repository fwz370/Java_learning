package com.itheima;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

public class Server {
    //定义一个集合，保存多个登录竟来的Socket管道
    public static final Map<Socket,String> onlineSockets = new HashMap<>();
    public static void main(String[] args) {
        System.out.println("服务器启动成功");
        try {
            //1.创建一个ServerSocket对象，并注册端口
            ServerSocket serverSocket = new ServerSocket(Constant.PORT);
            while (true) {
                //2.等待客户端连接
                System.out.println("等待客户端连接");
                Socket socket = serverSocket.accept();
                new ServerReaderThread(socket).start();
                System.out.println("一个客户端连接了");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
