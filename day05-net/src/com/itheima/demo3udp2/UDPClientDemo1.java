package com.itheima.demo3udp2;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class UDPClientDemo1 {
    public static void main(String[] args) throws Exception {
        //模拟UDP通信多发多收，客户端开发
        System.out.println("客户端启动..");
        //创建发送端对象
        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入要发送的数据：");
            String data = sc.nextLine();
            //如果输入的数据是exit，则结束发送
            if ("exit".equals(data)) {
                System.out.println("客户端结束..");
                socket.close();
                break;
            }
            //创建数据包对象
            byte[] bytes = data.getBytes();
            DatagramPacket packet = new DatagramPacket(bytes,bytes.length, InetAddress.getLocalHost(),8080);
            //发送数据
            socket.send(packet);
        }
    }
}
