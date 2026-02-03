package com.itheima;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


import static com.itheima.Server.onlineSockets;

public class ServerReaderThread extends  Thread{
    private Socket socket;
    public ServerReaderThread(Socket socket) {
        this.socket = socket;
    }
    @Override
    public void run() {
        try {
            //读取管道中的消息
            //分为三种：1.登录2.群发 3.私聊
            // 约定客户端发送的数据格式：1.登录 2.群发 3.私聊
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            while (true) {
                int type = dis.readInt();
                switch (type){
//                    case 1:
//                        //1.登录
//                        String username = dis.readUTF();
//                        //把登录的用户保存到集合中
//                        onlineSockets.put(socket,username);
//                        System.out.println("用户"+dis.readUTF()+"登录了");
//                        updateOnlineUser();
//                        break;
                    case 1:
                        String username = dis.readUTF(); // 读取一次用户名
                        Server.onlineSockets.put(socket, username);
                        System.out.println("用户" + username + "登录了");

                        // 向所有在线用户推送更新后的在线用户列表
                        updateOnlineUser();

                        // 单独向当前用户推送在线用户列表（包括他自己）
                        sendOnlineUserListToSelf(username);
                        break;


                    case 2:
                        //2.群发
                        String msg = dis.readUTF();
                        sendMsgToAll(msg);
                        break;
                    case 3:
                        //3.私聊
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("用户下线了"+socket.getInetAddress().getHostAddress());
            onlineSockets.remove(socket);//把下线的用户从集合中删除
        }
    }

    private void sendOnlineUserListToSelf(String username) {
        try {
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeInt(1); // 1代表在线用户列表
            Collection<String> onlineUsers = Server.onlineSockets.values();
            dos.writeInt(onlineUsers.size()); // 用户数量
            for (String user : onlineUsers) {
                dos.writeUTF(user);
            }
            dos.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



    //更新在线用户
    public void updateOnlineUser(){
        //获取在线的用户名称，转发给所有在线socket管道
        Collection<String> onlineUsers = Server.onlineSockets.values();
        for (Socket socket : onlineSockets.keySet()) {
            try {
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
                dos.writeInt(1);//1代表告诉客户端，这是在线用户列表 2代表群发 3代表私聊
                dos.writeInt(onlineUsers.size());//告诉客户端，有多少个用户
                for (String user : onlineUsers) {
                    dos.writeUTF(user);
                }
                dos.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

//    public void updateOnlineUser() {
//        Collection<String> onlineUsers = Server.onlineSockets.values();
//        // 创建副本避免并发修改异常
//        Map<Socket, String> safeCopy = new HashMap<>(Server.onlineSockets);
//        for (Map.Entry<Socket, String> entry : safeCopy.entrySet()) {
//            Socket clientSocket = entry.getKey();
//            try {
//                if (!clientSocket.isClosed()) { // 判断Socket是否有效
//                    DataOutputStream dos = new DataOutputStream(clientSocket.getOutputStream());
//                    dos.writeInt(1); // 1代表在线用户列表
//                    dos.writeInt(onlineUsers.size()); // 用户数量
//                    for (String user : onlineUsers) {
//                        dos.writeUTF(user);
//                    }
//                    dos.flush();
//                }
//            } catch (Exception e) {
//              e.printStackTrace();
//            }
//        }
//    }


    //群发
    public void sendMsgToAll(String msg){
        //获取所有socket对象的信息
        StringBuilder sb = new StringBuilder();
        String name = onlineSockets.get(socket);
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss EEE a");
        String time = df.format(now);

        String msgResult = sb.append(name).append(":").append(time).append("\r\n").append(msg).append("\r\n").toString();

        //把消息发送给所有在线的socket管道
        for (Socket socket : onlineSockets.keySet()) {
            try {
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
                dos.writeInt(2);
                dos.writeUTF(msgResult);//群发
                dos.flush();
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }

}
