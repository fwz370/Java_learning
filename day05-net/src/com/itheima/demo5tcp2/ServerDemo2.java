package com.itheima.demo5tcp2;


import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo2 {
    public static void main(String[] args) throws Exception {
        //模拟TCP通信多发多收，服务端开发
        System.out.println("服务端启动..");
        //1.创建一个服务器端对象，绑定端口号
        ServerSocket ss = new ServerSocket(9999);
        //2.调用accept方法，获取一个数据通道对象
        Socket socket = ss.accept();
        //3.使用Socket字节流，接收数据
        InputStream is = socket.getInputStream();
        //4.把字节输入流包装成特殊数据流对象
        DataInputStream dis = new DataInputStream(is);
        while (true) {
            //5.读取数据
            String msg = dis.readUTF();//等待读取客户端发送的数据
            System.out.println("服务端接收了数据:"+msg);
            //6.获取发送端的ip和端口
            System.out.println("发送端的ip："+socket.getInetAddress().getHostAddress()+
                    "发送端的端口："+socket.getPort());
            System.out.println("-----------");
        }
    }
}
