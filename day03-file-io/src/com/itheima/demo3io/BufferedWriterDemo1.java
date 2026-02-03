package com.itheima.demo3io;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class BufferedWriterDemo1 {
    public static void main(String[] args) {
        //目标：掌握缓冲字符输出流BufferedWriter的使用
        try (
                //1.创建一个文件字符输出流对象，构造方法中绑定要输出的目的地
                //try内的资源对象用完之后，会自动调用close方法关闭流
                //覆盖管道写法(写入的永远是最新的，旧的会被新的覆盖)
                FileWriter fw = new FileWriter("day03-file-io\\src\\Test5.txt");

                //把低级的字符输出流包装成高级的缓冲流
                BufferedWriter bw = new BufferedWriter(fw);
        ){
            //2.使用字符输出流对象中的方法write，把一个字符写入到文件中
            bw.write('a');
            bw.write(97);
            //换行的通用方法
            bw.write("\r\n");//换行

            //3.写入字符串
            bw.write("hello world");
            //缓冲字符输出流特有的方法newLine，用于换行
            bw.newLine();//换行

            //4.写入字符数组
            char[] chs = "hello world".toCharArray();
            bw.write(chs);
            bw.newLine();//换行

            //5.写入字符数组的指定部分
            bw.write(chs,0,3);
            bw.newLine();//换行

            //6.写入字符串的指定部分
            bw.write("hello world",0,5);
            bw.newLine();//换行

            //7.写入一个int类型的数据
            bw.write(100);//ASCII码100对应的字符是d
            bw.newLine();//换行

        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
