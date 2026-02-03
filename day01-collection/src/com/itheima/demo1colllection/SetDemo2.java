package com.itheima.demo1colllection;

import java.util.HashSet;
import java.util.Set;

public class SetDemo2 {
    public static void main(String[] args) {
        Student s1 = new Student("小王", 18, "北京", "1234455");
        Student s2 = new Student("小五", 16, "北京", "1234455");
        Student s3 = new Student("小六", 19, "北京", "1234455");
        Student s4 = new Student("小王", 18, "北京", "1234455");

        Set<Student> set = new HashSet<>();
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);

        System.out.println(set);

    }
}
