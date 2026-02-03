package com.itheima.demo3io;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class FileOutputStreamDemo1 {
    public static void main(String[] args) throws IOException {
        //目标：掌握文件字节输出流FileOutputStream的使用
        //1.创建一个文件字节输出流对象，构造方法中绑定要输出的目的地
        //覆盖管道写法(写入的永远是最新的，旧的会被新的覆盖)
        OutputStream os1 = new FileOutputStream("day03-file-io\\src\\Test3.txt");
        //追加管道写法
        OutputStream os2 = new FileOutputStream("day03-file-io\\src\\Test3.txt",true);

        //2.使用文件字节输出流对象中的方法write，把数据写入到文件中,只写入一个字节
        os1.write(97);
        os1.write('a');

        //写入换行
        os1.write("\r\n".getBytes());

        //3.写入字节数组
        byte[] bytes = "我爱你中国666".getBytes();
        os1.write(bytes);
        os1.write("\r\n".getBytes());

        //4.写入字节数组的指定部分
        //索引0开始，写入3个字节,因为我是中文，一个汉字三个字节，所以我写入了
        os1.write(bytes,0,3);

        //流关资源，必须关闭
        os1.close();
    }
}
