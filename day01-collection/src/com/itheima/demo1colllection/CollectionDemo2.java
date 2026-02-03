package com.itheima.demo1colllection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;

public class CollectionDemo2 {

    public static void main(String[] args) {

        Collection<String> clist = new ArrayList<>();

        //添加元素
        clist.add("hello");
        clist.add("world");
        clist.add("java");
        System.out.println(clist);


        //Collection的遍历方式1：迭代器
        Iterator<String> it = clist.iterator();
        while(it.hasNext())
        {
            String s = it.next();
            System.out.println(s);
        }

        System.out.println("--------");

        //Collection的遍历方式2:for循环
        for(String s :clist)
        {
            System.out.println(s);
        }

        System.out.println("--------");

        //Collection的遍历方式3：lambda表达式
        //首先匿名内部类写法
        clist.forEach(new Consumer<String>() {
            @Override
            public void accept (String s){
                System.out.println(s);
            }
        });
        //再lambda表达式写法
        clist.forEach(s ->System.out.println(s));
        System.out.println("--------");


        //关于Collection遍历删除元素的注意点
        Iterator<String> it1 = clist.iterator();
        while(it1.hasNext())
        {
            String s = it1.next();
            if("hello".equals(s))
            {
                it1.remove();
            }
        }

        //增强for循环遍历不支持删除元素




    }

}
