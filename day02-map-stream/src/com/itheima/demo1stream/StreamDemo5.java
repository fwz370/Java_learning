package com.itheima.demo1stream;

import java.util.*;

public class StreamDemo5 {
    public static void main (String[] args) {
        sum();
        sum(10);
        sum(10,20,30);
        sum(new int[]{10,20,30});

        //认识Collections工具类
        List<String> list = new ArrayList<>();
        //1.Collections.addAll()作用批量添加元素
        Collections.addAll(list,"张三","小王","小六");
        System.out.println(list);

        //2.Collections.shuffle()作用：打乱list集合元素顺序
        Collections.shuffle(list);
        System.out.println(list);

        //3.Collections.reverse()作用：对list集合元素进行反转
        Collections.reverse(list);
        System.out.println(list);
    }

    //可变形参,可以添加多个参数，数组
    //注意：可变参数只有一个，可变形参必须放在参数列表的最后一个位置
    public static void sum(int...nums){

        //nums本质是一个数组
        System.out.println(nums.length);
        System.out.println(Arrays.toString(nums));
        System.out.println("---------------------");
    }
}
