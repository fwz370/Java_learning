package com.itheima.demo3io;

import java.io.FileReader;

public class FileReaderDemo1 {
    public static void main(String[] args) {
        //目标：掌握文件字符输入流FileReader的使用
        //1.创建一个字符输入流对象，构造方法中绑定要输入的字符文件
        try (
            FileReader fr = new FileReader("day03-file-io\\src\\Test2.txt");
        ){
            //2.定义一个字符数组，存储每次读取的字符
            char[] chs = new char[3];
            int len;
            while ((len = fr.read(chs)) != -1) {
                System.out.print(new String(chs,0,len));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
