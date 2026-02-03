package com.itheima.ui;

import javax.swing.*;
import java.awt.*;
import java.io.DataOutputStream;
import java.net.Socket;

public class ChatEntryFrame extends JFrame {
    // 输入昵称的文本框
    private JTextField nicknameField;
    // 进入按钮和取消按钮
    private JButton enterButton;
    private JButton cancelButton;
    private Socket socket;//记住当前的Socket对象

    public ChatEntryFrame() {
        // 1. 窗口基础设置
        this.setTitle("局域网聊天室");
        this.setSize(350, 220);
        // 窗口居中
        this.setLocationRelativeTo(null);
        // 关闭窗口时退出程序
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 不允许调整窗口大小
        this.setResizable(false);

        // 2. 构建界面组件
        initComponents();
        // 3. 组装界面
        assembleUI();
    }

    // 初始化所有界面组件
    private void initComponents() {
        nicknameField = new JTextField(15);
        enterButton = new JButton("登录");
        cancelButton = new JButton("取消");

        // 取消按钮的点击事件：退出程序
        cancelButton.addActionListener(e -> System.exit(0));

        // 进入按钮的点击事件：可以在这里添加后续逻辑
        enterButton.addActionListener(e -> {
            String nickname = nicknameField.getText();
            nicknameField.setText("");
            if (!nickname.isEmpty()) {
//                JOptionPane.showMessageDialog(this, "欢迎，" + nickname + "！");
                // 后续可以在这里跳转到聊天主界面
                try {
                    login(nickname);//登录
                    new ClientChatFrame(nickname, socket).setVisible(true);//跳转到聊天界面
                    this.dispose();// 关闭登录窗口
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(this, "请输入您的昵称！", "提示", JOptionPane.WARNING_MESSAGE);
            }
        });
    }

    // 组装界面布局
    private void assembleUI() {
        // 使用流式布局 + 面板来排版
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        // 昵称输入行
        JPanel nicknamePanel = new JPanel();
        nicknamePanel.add(new JLabel("昵称："));
        nicknamePanel.add(nicknameField);

        // 按钮行
        JPanel buttonPanel = new JPanel();
        enterButton.setBackground(Color.BLUE);
        enterButton.setForeground(Color.WHITE);
        cancelButton.setBackground(Color.RED);
        cancelButton.setForeground(Color.WHITE);
        buttonPanel.add(enterButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(cancelButton);

        // 添加到主面板
        mainPanel.add(nicknamePanel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);

        this.add(mainPanel);
    }


    private void login(String nickname) throws Exception {
        // 发送登录请求给服务器
        // 1. 创建 Socket 对象并赋值给成员变量
        socket = new Socket(Constant.SERVER_IP, Constant.PORT);
        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        dos.writeInt(1);
        dos.writeUTF(nickname);
        dos.flush();
    }

    public static void main(String[] args) {
        new ChatEntryFrame().setVisible(true);
    }
}