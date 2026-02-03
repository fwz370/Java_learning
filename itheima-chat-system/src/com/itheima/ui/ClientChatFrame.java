package com.itheima.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.List;

public class ClientChatFrame extends JFrame implements ActionListener {
    // 聊天显示区域
    private JTextArea chatArea;
    // 输入框
    private JTextField inputField;
    // 在线人员列表
    private JList<String> onlineUsersList=new JList<>(new DefaultListModel<>());;
    // 发送按钮
    private JButton sendButton;
    // Socket对象
    private Socket socket;

    public ClientChatFrame() {
        // 初始化界面
        initView();
    }

    public ClientChatFrame(String nickname, Socket socket) {
        this();//先调用无参构造,初始化界面
        this.setTitle(nickname+"的聊天界面");
        this.socket=socket;

        new ClientReaderThread(socket,this).start();

    }

    private void initView() {
        // 窗口基础设置
        this.setTitle("在线聊天");
        this.setSize(700, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// 设置关闭窗口，退出程序
        this.setLayout(new BorderLayout());

        // 1. 主容器：左侧聊天区 + 右侧在线列表
        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        mainSplit.setDividerLocation(600); // 分割线位置
        mainSplit.setResizeWeight(0.8);

        // --- 左侧聊天面板 ---
        JPanel chatPanel = new JPanel(new BorderLayout());

        // 聊天显示区
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(245, 245, 245));
        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatPanel.add(chatScroll, BorderLayout.CENTER);

        // 底部输入区域
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("发送");
        // 点击发送按钮，发送消息
        sendButton.addActionListener(e ->  {
            String message = inputField.getText().trim();
            if (!message.isEmpty()) {
                chatArea.append("我：" + message + "\n");
            }
            inputField.setText("");
            //发送消息给服务器
            sendMsgToServer(message);
        });

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        chatPanel.add(inputPanel, BorderLayout.SOUTH);

        // --- 右侧在线人员面板 ---
        JPanel userPanel = new JPanel(new BorderLayout());
        userPanel.setBorder(BorderFactory.createTitledBorder("在线人员"));

        // 将onlineUsersList 添加到面板中
        JScrollPane userListScrollPane = new JScrollPane(onlineUsersList);
        userPanel.add(userListScrollPane, BorderLayout.CENTER);

        mainSplit.setRightComponent(userPanel);


        // 组装主容器
        mainSplit.setLeftComponent(chatPanel);
        mainSplit.setRightComponent(userPanel);
        this.add(mainSplit, BorderLayout.CENTER);

        // 窗口居中显示
        this.setLocationRelativeTo(null);
    }

    private void sendMsgToServer(String message) {
        try {
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeInt(2);
            dos.writeUTF(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sendButton) {
            // 获取输入内容
            String message = inputField.getText().trim();
            if (!message.isEmpty()) {
                // 添加到聊天区
                chatArea.append("我：" + message + "\n");
                // 清空输入框
                inputField.setText("");
                // 自动滚动到底部
                chatArea.setCaretPosition(chatArea.getDocument().getLength());
            }
        }
    }

    public static void main(String[] args) {
        // 启动界面
            new ClientChatFrame().setVisible(true);
    }

    public void updateOnlineUsers(String[] onLineNames) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("更新在线用户列表: " + Arrays.toString(onLineNames));
            onlineUsersList.setListData(onLineNames);
        });

    }
    public void setMsgToWin(String message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append(message + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }

}