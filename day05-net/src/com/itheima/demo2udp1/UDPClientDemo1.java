package com.itheima.demo2udp1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPClientDemo1 {
    public static void main(String[] args) throws Exception {
        //模拟UDP通信一发一收，客户端开发
        System.out.println("客户端启动..");
        //创建发送端对象
        DatagramSocket socket = new DatagramSocket();
        //创建数据包对象
        byte[] bytes = "hello,udp".getBytes();
        /**
         * 参数一：数据或字节数组
         * 参数二：发送数据的长度
         * 参数三：指定接收端的ip
         * 参数四：指定接收端的端口
         */
        DatagramPacket packet = new DatagramPacket(bytes,bytes.length, InetAddress.getLocalHost(),8080);
        //发送数据
        socket.send(packet);
        //关闭发送端
        socket.close();
    }
}
