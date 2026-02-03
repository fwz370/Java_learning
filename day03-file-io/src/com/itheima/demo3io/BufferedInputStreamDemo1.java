package com.itheima.demo3io;


import java.io.*;

public class BufferedInputStreamDemo1 {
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
                //把低级的字节输入流包装成高级的缓冲流
                InputStream bis = new BufferedInputStream(fis);
                OutputStream fos = new FileOutputStream(destPath);
                //把低级的字节输出流包装成高级的缓冲流
                OutputStream bos = new BufferedOutputStream(fos);
            ){
            byte[] bytes = new byte[1024];
            int b;
            while ((b =bis.read(bytes)) != -1) {
                bos.write(bytes, 0, b);
            }
            System.out.println("复制完成");
        }
         catch(Exception e){
                e.printStackTrace();
            }
        }

}
