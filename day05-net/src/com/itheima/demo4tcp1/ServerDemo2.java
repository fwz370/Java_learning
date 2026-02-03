package com.itheima.demo4tcp1;


import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerDemo2 {
    public static void main(String[] args) throws Exception {
        //模拟TCP通信一发一收，服务端开发
        System.out.println("服务端启动..");
        //1.创建一个服务器端对象，绑定端口号
        ServerSocket ss = new ServerSocket(9999);
        //2.调用accept方法，获取一个数据通道对象
        Socket socket = ss.accept();
        //3.使用Socket字节流，接收数据
        InputStream is = socket.getInputStream();
        //4.把字节输入流包装成特殊数据流对象
        DataInputStream dis = new DataInputStream(is);
        //5.读取数据
        int id = dis.readInt();
        String msg = dis.readUTF();
        System.out.println("服务端接收了数据："+id+":"+msg);
        //6.获取发送端的ip和端口
        System.out.println("发送端的ip："+socket.getInetAddress().getHostAddress()+
                "发送端的端口："+socket.getPort());
    }
}
