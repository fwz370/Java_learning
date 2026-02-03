package com.itheima.demo3io;

import java.io.BufferedReader;
import java.io.FileReader;

public class BufferedReaderDemo1 {
    public static void main(String[] args) {
        //1.创建一个字符输入流对象，构造方法中绑定要输入的字符文件
        try (
                FileReader fr = new FileReader("day03-file-io\\src\\Test3.txt");
                //把低级的字符输入流包装成高级的缓冲流
                BufferedReader br = new BufferedReader(fr);
        ){
//            //2.通用方法：定义一个字符数组，存储每次读取的字符
//            char[] chs = new char[3];
//            int len;
//            while ((len = br.read(chs)) != -1) {
//                System.out.print(new String(chs,0,len));
//            }

            //2.使用缓冲字符输入流的特殊方法readLine方法，一次读取一行数据
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
