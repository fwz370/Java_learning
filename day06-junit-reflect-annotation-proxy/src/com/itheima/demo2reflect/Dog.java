package com.itheima.demo2reflect;

import lombok.Data;

@Data
public class Dog {
    private String name;
    private int age;
    private String hobby;

    private Dog() {
    }
    private Dog(String name) {
        this.name = name;
    }
    public Dog(String name, int age) {
        System.out.println("有参构造执行了");
        this.name = name;
        this.age = age;
    }

    public void eat() {
        System.out.println("吃骨头");
    }
    private String eat(String name) {
        System.out.println(name+"吃骨头");
        return "狗说：汪汪汪";
    }

}
