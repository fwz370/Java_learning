package com.itheima.demo6tcp3;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientDemo1 {
    public static void main(String[] args) throws Exception {
        //模拟TCP通信的多收多发，支持多个客户端开发
        //1.创建一个Socket管道对象，构造方法中绑定服务器的IP地址和端口号
       Socket socket = new Socket("127.0.0.1",9999);
       System.out.println("客户端启动..");

        //2.使用Socket字节流，发送数据
        OutputStream os = socket.getOutputStream();
        //3.为了高效，把字节输出流包装成特殊数据流对象
        DataOutputStream dos = new DataOutputStream(os);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入数据：");
            String msg = sc.nextLine();
            if ("exit".equals(msg)) {
                System.out.println("客户端退出..");
                dos.close();//关闭管道
                socket.close();//关闭Socket
                break;
            }
            dos.writeUTF(msg);
            dos.flush();//刷新缓冲区
        }
    }
}
