package com.itheima.demo1colllection;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Teacher {
    private String name;
    private int age;
    private Double salary;

    @Override
    public String toString() {
        return "Teacher [name=" + name + ", age=" + age + ", salary=" + salary + "]"+"\n";
    }


    //自定义比较方式一：对象类实现一个Comparable比较接口，重写compareTo方法
//    @Override
//    public int compareTo(Teacher o) {
//        if(this.age > o.age)
//            return 1;
//        if(this.age < o.age)
//            return -1;
//        return 0;
//    }
}
