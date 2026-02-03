package com.itheima.demo4commonsio;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;

public class CommonsIODemo1 {
    public static void main(String[] args) throws Exception {
        //IO框架
        //复制文件操作
        FileUtils.copyFile(new File("day03-file-io\\src\\Test2.txt"), new File("day03-file-io\\src\\Test6.txt"));

    }

}
