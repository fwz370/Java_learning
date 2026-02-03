package com.itheima.demo1inetaddress;

import java.net.InetAddress;

public class InetAddressDemo1 {
    public static void main(String[] args) {
        try {

            //创建本机ip对象
            InetAddress inet1 = InetAddress.getLocalHost();
            //2.通过该IP对象获取主机名
            String hostName = inet1.getHostName();
            System.out.println(hostName);
            //3.通过该IP对象获取主机地址
            String hostAddress = inet1.getHostAddress();
            System.out.println(hostAddress);

            //创建其他ip对象
            InetAddress inet2 = InetAddress.getByName("www.baidu.com");
            System.out.println(inet2.getHostName());
            System.out.println(inet2.getHostAddress());

            //判断是否5秒内可不可以ping通
            System.out.println(inet2.isReachable(5000));
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
