package com.itheima.demo3udp2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPserverDemo2 {
    public static void main(String[] args) throws  Exception{
        //模拟UDP通信多发多收，服务端开发
        System.out.println("服务端启动..");
        //1.创建一个接受端对象，注册端口
        DatagramSocket socket = new DatagramSocket(8080);
        //2.创建一个数据包对象，接收数据
        byte[] bytes = new byte[1024*64];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        while (true) {
            //3.接收数据,将数据封装到数据包对象中
            socket.receive(packet);//阻塞式接收数据
            //4.解析数据包对象
            String data = new String(bytes, 0, packet.getLength());
            System.out.println("服务端接收了："+data);
            //5.获取发送端的ip和端口
            System.out.println("发送端的ip："+packet.getAddress().getHostAddress()+"发送端的端口："+packet.getPort());

            System.out.println("-----------");
        }
    }
}
