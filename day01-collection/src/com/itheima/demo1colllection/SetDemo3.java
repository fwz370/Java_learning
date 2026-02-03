package com.itheima.demo1colllection;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo3 {
    public static void main(String[] args) {

     Teacher s1 = new Teacher("小王", 18,6000.0);
     Teacher s2 = new Teacher("小六", 17,8000.0);
     Teacher s3 = new Teacher("小李", 19,9000.0);

        //自定义比较方式二：使用匿名内部类
        Set<Teacher> teachers = new TreeSet<>(new Comparator<Teacher>() {
            @Override
            public int compare(Teacher o1, Teacher o2) {
                return Double.compare(o1.getSalary(),o2.getSalary());
            }
        });


     teachers.add(s1);
     teachers.add(s2);
     teachers.add(s3);
     System.out.println(teachers);
    }
}
