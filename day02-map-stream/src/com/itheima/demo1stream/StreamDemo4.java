package com.itheima.demo1stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo4 {

    public static void main(String[] args) {
        Teacher t1 = new Teacher("小王", 18, 1000);
        Teacher t2 = new Teacher("小李", 17, 2000);
        Teacher t3 = new Teacher("小孙", 19, 3000);

        List<Teacher> teachers = new ArrayList<>();
        teachers.add(t1);
        teachers.add(t2);
        teachers.add(t3);

        teachers.stream().filter(t -> t.getAge() >= 18).forEach(System.out::println);

        System.out.println("--------------------------------");

        long count = teachers.stream().filter(t -> t.getAge() >= 18).count();
        System.out.println(count);

        System.out.println("--------------------------------");

        //获取集合中薪水最高的老师对象.因为可能返回空对象,所以用安全的Optional接收
        Optional<Teacher> maxSalaryTeacher = teachers.stream().max((o1, o2) -> o1.getSalary() - o2.getSalary());
        System.out.println(maxSalaryTeacher.get());
        System.out.println("--------------------------------");

        List<Teacher> list = new ArrayList<>();
        list.add(new Teacher("小一", 18, 1000));
        list.add(new Teacher("小二", 17, 2000));
        list.add(new Teacher("小三", 19, 3000));
        list.add(new Teacher("小四", 16, 4000));
        list.add(new Teacher("小五", 18, 5000));

        //用数组或者集合收集流中的元素,集合或者数组的泛型必须和流中元素类型一致,流只能使用（收集）一次
        System.out.println("---------------收集到list中----------------");
         Stream<Teacher> teachers1 = list.stream().filter(t -> t.getAge() >= 18);
         //收集到List集合中
          List<Teacher> list1 = teachers1.collect(Collectors.toList());
          System.out.println(list1);
    }
}
