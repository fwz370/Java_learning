package com.itheima.demo1stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo1 {
    public static void main(String[] args) {
        //stream流: java8之后出现的,用于操作集合和数组的数据，结合lambda表达式的语法

        //传统方式处理集合
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("小王");
        list.add("小六");
        list.add("王二");
        list.add("李四");
        list.add("小李");

        List<String> newlist = new ArrayList<>();
        for (String s : list) {
            if(s.startsWith("小")){
                newlist.add(s);
            }
        }
        System.out.println(newlist);

        //stream流方式处理集合
        List<String> newlist2 = list.stream().filter(s -> s.startsWith("小")).collect(Collectors.toList());
        System.out.println(newlist2);
    }
}
