package com.itheima.demo5_synchronized_method;

public class ThreadDemo1 {
    public static void main(String[] args) {
        Account acc = new Account("ICBC-100",100000);
         new DrawThread("小明", acc).start();
         new DrawThread("小红", acc).start();
    }

}
