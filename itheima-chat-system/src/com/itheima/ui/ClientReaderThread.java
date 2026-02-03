package com.itheima.ui;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;


public class ClientReaderThread extends  Thread{
    private Socket socket;
    private ClientChatFrame chatFrame;
    private DataInputStream dis;
    public ClientReaderThread(Socket socket, ClientChatFrame chatFrame) {
        this.socket = socket;
        this.chatFrame = chatFrame;
    }

    @Override
    public void run() {
        try {
            //读取管道中的消息
            // 约定客户端发送的数据格式：1.登录 2.群发
            dis = new DataInputStream(socket.getInputStream());
            while (true) {
                int type = dis.readInt();
                switch (type){
                    case 1:
                       updateClientOnlineUserList();
                        break;
                    case 2:
                        getMsgToWin();
                        break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getMsgToWin() throws Exception {
        String msg = dis.readUTF();
        chatFrame.setMsgToWin(msg);
    }

    //更新在线用户
    public void updateClientOnlineUserList() throws Exception {
        //1.读取有多少个在线用户
        int count =dis.readInt();
        //2.循环读取用户信息
        String[] onLineNames = new String[count];
        for (int i = 0; i < count; i++) {
            String username = dis.readUTF();
            onLineNames[i] = username;
        }
        chatFrame.updateOnlineUsers(onLineNames);
    }


}
