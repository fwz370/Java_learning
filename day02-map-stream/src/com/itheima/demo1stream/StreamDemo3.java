package com.itheima.demo1stream;

import java.util.ArrayList;
import java.util.List;

public class StreamDemo3 {
    public static void main(String[] args) {
        //需求：将集合中的元素进行过滤，将长度大于5的元素过滤出来
        List<String> list1 = new ArrayList<>();
        list1.add("hello");
        list1.add("world");
        list1.add("javase");
        list1.add("javaee");
        list1.add("spring");
        list1.stream().filter(s -> s.length() > 5).forEach(System.out::println);

        System.out.println("--------------------------------");
        //需求：将集合中的元素进行排序
        List<Double> list2=new ArrayList<>();
        list2.add(10.0);
        list2.add(20.0);
        list2.add(5.0);
        list2.add(15.0);
        list2.add(30.0);

        //默认升序
        list2.stream().sorted().forEach(System.out::println);
        System.out.println("--------------------------------");
        //降序
        list2.stream().sorted((o1, o2) -> Double.compare(o2,o1)).forEach(System.out::println);
        System.out.println("---------------取降序的前两名-----------------");
        list2.stream().sorted((o1, o2) -> Double.compare(o2,o1)).limit(2).forEach(System.out::println);
        //跳过
        System.out.println("---------------跳过前两名-----------------");
        list2.stream().sorted((o1, o2) -> Double.compare(o2,o1)).skip(2).forEach(System.out::println);
        //去重
        System.out.println("---------------去重-----------------");
        list2.stream().distinct().forEach(System.out::println);
        //注意：自定义去重要重写hashcode和equals方法

        //映射/加工方法，将流中的元素进行映射，映射为另一个元素（把流上的元素经过映射后，得到一个新的元素，再放回流上）
        list2.stream().map(s ->"加10后"+ (s +10)).forEach(System.out::println);

        //合并流

    }
}

