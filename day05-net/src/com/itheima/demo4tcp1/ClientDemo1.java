package com.itheima.demo4tcp1;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientDemo1 {
    public static void main(String[] args) throws Exception {
        //模拟TCP通信的一收一发，客户端开发
        //1.创建一个Socket管道对象，构造方法中绑定服务器的IP地址和端口号
       Socket socket = new Socket("127.0.0.1",9999);
       System.out.println("客户端启动..");

        //2.使用Socket字节流，发送数据
        OutputStream os = socket.getOutputStream();
        //3.为了高效，把字节输出流包装成特殊数据流对象
        DataOutputStream dos = new DataOutputStream(os);
        dos.writeInt(1);
        dos.writeUTF("hello,tcp");

        //4.关闭流资源
        socket.close();
    }
}
