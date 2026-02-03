package com.itheima.demo1stream;

import java.util.*;
import java.util.stream.Stream;

public class StreamDemo2 {
    public static void main(String[] args){
        //获取stream流的方式
        //方式一：获取集合的stream流，调用集合提供的stream()方法
        Collection<String> list = new ArrayList<>();
        Stream<String> s1 = list.stream();

        //方式二：Map集合获取stream流
        Map<String,Integer> map = new HashMap<>();
        //获取键的stream流
        Stream<String> s2 = map.keySet().stream();
        //获取值的stream流
        Stream<Integer> s3 = map.values().stream();
        //获取键值对的stream流
        Stream<Map.Entry<String,Integer>> s4 = map.entrySet().stream();

        //方式三:获取数组stream流，调用Arrays类中的静态方法stream()
        String[] arr = {"张三","小王","小六"};
        Stream<String> s5 = Arrays.stream(arr);

        //方式四:通过Stream类中的静态方法of()
        Stream<String> s6 = Stream.of(arr);

    }
}
