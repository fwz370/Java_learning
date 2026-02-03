package com.itheima.demo1colllection;

import java.util.*;
import java.util.function.Consumer;

public class CollectionDemo1 {
    public static void main(String[] args) {

        Collection<String> clist= new ArrayList<>();

        //添加元素
        clist.add("hello");
        clist.add("world");
        clist.add("java");
        System.out.println(clist);


        //Collection的遍历方式1：迭代器
        Iterator<String> it = clist.iterator();
        while (it.hasNext()){
            String s = it.next();
            System.out.println(s);
        }

        System.out.println("--------");

        //Collection的遍历方式2:for循环
        for (String s : clist) {
            System.out.println(s);
        }

        System.out.println("--------");

        //Collection的遍历方式3：lambda表达式
        //首先匿名内部类写法
        clist.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });
        //再lambda表达式写法
        clist.forEach(s -> System.out.println(s));
        System.out.println("--------");

        //获取集合的大小
        System.out.println(clist.size());

        //判断集合中是否包含某个元素
        System.out.println(clist.contains("hello"));

        //删除元素
        clist.remove("java");

        //判断集合是否为空
        System.out.println(clist.isEmpty());

        //清空集合
        clist.remove("hello");

        //集合转数组
        Object[] arr = clist.toArray();
        System.out.println(Arrays.toString(arr));

        //创建集合对象，下面写法是接口引用实现类对象
        List<String> list = new ArrayList<>();
        //List的特点：有序，可重复，有索引
        list.add("hello");
        list.add("world");
        list.add("java");
        list.add("hello");

        System.out.println(list);
        System.out.println(list.get(0));


        //Set的特点：无序，不可重复,无索引
        Set<String> set = new HashSet<>();
        set.add("hello");
        set.add("world");
        set.add("java");
        set.add("hello");
        System.out.println(set);



    }
}
