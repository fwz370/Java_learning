package com.itheima.demo2recursion;

import java.io.File;

public class FileSearchTestDemo1 {
    public static void main(String[] args) {
        File f1=new File("D:\\");
        SearchFile(f1,"HelloWorld.java");

    }

    /**
     * 通过递归查找文件
     * @param f1 希望查找到文件（夹）名
     * @param s 被查找的文件（夹）名
     */
    private static void SearchFile(File f1, String s) {
        //判断文件是否存在
        if (!f1.exists()) {
            return;
        }
        //获取文件（夹）下的所有文件
        File[] files = f1.listFiles();

        if (files != null&& files.length > 0) {
            for (File file : files) {
                if (file.isFile()) {
                    if (file.getName().equals(s)) {
                        System.out.println(file.getAbsolutePath());
                    }
                } else {
                    SearchFile(file, s);
                }
            }
        }

    }


}
