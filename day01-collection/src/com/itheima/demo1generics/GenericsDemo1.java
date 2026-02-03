package com.itheima.demo1generics;

import java.util.ArrayList;

public class GenericsDemo1 {
    public static void main(String[] args) {

        ArrayList<String> list =new ArrayList<String>();
        list.add("java");
        list.add("php");
        //因为约束了只能是String类型，所以下面的添加不合法
//        list.add(23);
//        list.add(99.9);
//        list.add(true);
//        list.add('a');

        for (int i = 0; i < list.size(); i++) {
            String s=list.get(i);
            System.out.println(s);
        }
    }

}
