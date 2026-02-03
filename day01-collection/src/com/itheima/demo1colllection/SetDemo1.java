package com.itheima.demo1colllection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo1 {

    //Set集合包括HashSet、LinkedHashSet、TreeSet
    public static void main(String[] args) {
        //HashSet集合的特点：无序，不可重复,无索引
        Set<String> set1 = new HashSet<>();
        set1.add("hello");
        set1.add("world");
        set1.add("java");
        set1.add("java");
        set1.add("hello");
        System.out.println(set1);

        //LinkedHashSet集合的特点：有序，不可重复,无索引
        Set<String> set2=new LinkedHashSet<>();
        set2.add("hello");
        set2.add("world");
        set2.add("java");
        set2.add("java");
        set2.add("hello");
        System.out.println(set2);

        //TreeSet集合的特点：排序，不可重复,无索引
        Set<Double> set3=new TreeSet<>();
        set3.add(3.14);
        set3.add(5.6);
        set3.add(1.0);
        set3.add(1.0);
        set3.add(2.0);
        System.out.println(set3);
    }
}
