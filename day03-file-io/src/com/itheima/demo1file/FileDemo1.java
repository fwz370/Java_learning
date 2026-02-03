package com.itheima.demo1file;

import java.io.File;

public class FileDemo1 {
    //创建File对象代表一个文件或文件夹
    public static void main(String[] args) {
        File f1 = new File("D:\\屏幕截图 2026-01-15 093211.png");
        System.out.println(f1.length());//获取文件大小
        System.out.println(f1.getName());//获取文件名
        System.out.println(f1.isFile());//判断是否是文件
        System.out.println(f1.isDirectory());//判断是否是文件夹


        //如果没有文件或文件夹，创建文件或者文件夹
        File f2 = new File("D:\\C++资料\\test");
        System.out.println(f2.exists());//判断文件是否存在
        System.out.println(f2.mkdir());//创建文件夹,如果文件夹存在，返回false
        //创建多级文件夹
        File f3 = new File("D:\\C++资料\\test\\test1\\test2");
        System.out.println(f3.mkdirs());

        //删除文件或者文件夹
        System.out.println(f3.delete());

        //遍历文件
        File f4 = new File("D:\\C++资料\\C++编程课-课件【目录版】");
        String[] files1 = f4.list();
        for (String file : files1) {
            System.out.println(file);//获取文件或者文件夹名称,只能访问当前文件夹下的内容
        }

        File[] files2 = f4.listFiles();
        for (File file : files2) {
            System.out.println(file.getAbsoluteFile());//获取文件的绝对路径
        }

        /**
         * 获取当前目录下的所有文件或者文件夹
         * 1.File类提供了listFiles()方法
         * 2.listFiles()方法返回的是File[]数组
         * 3.listFiles()方法可以获取当前目录下的所有文件或者文件夹
         * 4.当主调用listFiles()方法时，文件不存在时，返回null
         */
    }
}
