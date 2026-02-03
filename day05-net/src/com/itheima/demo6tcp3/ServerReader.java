package com.itheima.demo6tcp3;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class ServerReader extends  Thread{
    private Socket socket;
    public ServerReader(Socket socket) {
        this.socket = socket;
    }
    @Override
    public void run() {
        try {
            //读取管道中的消息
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
