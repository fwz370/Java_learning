package com.itheima.demo3io;

import java.io.FileWriter;

public class FileWriterDemo1 {
    public static void main(String[] args) {
        //目标：掌握文件字符输出流FileWriter的使用

        try (
                //1.创建一个文件字符输出流对象，构造方法中绑定要输出的目的地
                //try内的资源对象用完之后，会自动调用close方法关闭流
                //覆盖管道写法(写入的永远是最新的，旧的会被新的覆盖)
                FileWriter fw = new FileWriter("day03-file-io\\src\\Test5.txt");
                //追加管道写法
                //FileWriter fw = new FileWriter("day03-file-io\\src\\Test5.txt",true);
         ){
            //2.使用字符输出流对象中的方法write，把一个字符写入到文件中
            fw.write('a');
            fw.write(97);
            fw.write("\r\n");//换行

            //3.写入字符串
            fw.write("hello world");
            fw.write("\r\n");//换行

            //4.写入字符数组
            char[] chs = "hello world".toCharArray();
            fw.write(chs);
            fw.write("\r\n");//换行

            //5.写入字符数组的指定部分
            fw.write(chs,0,3);
            fw.write("\r\n");//换行

            //6.写入字符串的指定部分
            fw.write("hello world",0,5);
            fw.write("\r\n");//换行

            //7.写入一个int类型的数据
            fw.write(100);//ASCII码100对应的字符是d
            fw.write("\r\n");//换行

        }catch (Exception e) {
            e.printStackTrace();
        }
        //2.使用字符输出流对象中的方法write，把数据写入到文件中
    }
}
