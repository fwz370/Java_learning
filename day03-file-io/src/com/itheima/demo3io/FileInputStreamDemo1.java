package com.itheima.demo3io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class FileInputStreamDemo1 {
    /**
     * 按照IO流的方向分为
     * 输入流和输出流
     * 输入流：从数据源（文件、网络、键盘）中获取数据
     * 输出流：向数据源（文件、网络、控制台）中写入数据
     *
     * 按照流的内容IO流分为
     * 字节流和字符流
     * 字节流：适合操作所有类型的文件，如图片、音频、视频等等
     * 字符流：只适合操作文本文件，如.txt .java .javaScript .xml .html .css
     *
     * IO流体系：
     * 字节输入流InputStream，字节输出流Outstream，字符输入流Reader，字符输出流Writer
     */
    public static void main(String[] args) throws IOException {

        //目标：掌握文件字节流读取文件中的字节数组到内存中去
        //1.创建输入流对象管道于源文件接通
        InputStream is = new FileInputStream("day03-file-io\\src\\Test2.txt");

        //2.开始读取文件中的字节并输出
        //定义一个变量存储每次读取的字节（仅一个字节，有乱码的可能）
//        int a;
//        while ((a = is.read()) != -1) {
//            System.out.print((char) a);
//        }
        //定义一个字节数组，存储每次读取的字节数组（多个字节，无乱码）
        byte[] bytes = new byte[3];
        int b;
        while ((b = is.read(bytes)) != -1) {
            System.out.print(new String(bytes,0,b));
        }

        //面对中文乱码情况，建议小文件，一次性全部读取字节数组，将字节数组转换成字符串输出
        //3.关闭输入流，释放系统资源
        is.close();
    }
}
