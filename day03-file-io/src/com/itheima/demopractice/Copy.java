package com.itheima.demopractice;


import com.itheima.demo3io.FileInputStreamDemo1;

import java.io.*;

public class Copy {
    public static void main(String[] args){
        //目标：完成文件拷贝
        //1.创建输入流对象管道，绑定要输入的文件(源文件)
        //2.创建输出流对象管道，绑定要输出的文件(目标文件)复制过去时候必须带文件名
        copyFile("day03-file-io\\src\\Test2.txt","day03-file-io\\src\\Test4.txt");
    }
    public static void copyFile(String srcPath,String destPath){

        //try里面放括号里面创建流对象,这些流对象就是资源会自动关闭
        try(
            InputStream fis = new FileInputStream(srcPath);
            OutputStream fos = new FileOutputStream(destPath);
            ){
            byte[] bytes = new byte[1024];
            int b;
            while ((b = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, b);
            }
        }
         catch(Exception e){
                e.printStackTrace();
            }
        }

}
