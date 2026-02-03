package com.itheima.demo2recursion;


public class RecursionDemo1 {
    public static void main(String[] args) {
        //注意：递归死循环会导致栈内存溢出StackOverflowError
        //通过求n的阶乘来演示递归
        int result1 = factorial(5);
        System.out.println(result1);

        System.out.println("--------");
        //通过求1加到n的加法来演示递归
        int result2 = sum(5);
        System.out.println(result2);

        System.out.println("--------");
        //猴子偷桃的问题来演示递归
        int result3 = monkeyhas(3);
        System.out.println(result3);
    }

    private static int monkeyhas(int i) {
        if(i == 10){
            return 1;
        }
        return 2 * monkeyhas(i+1)+2;
    }

    private static int factorial(int i) {
        if(i == 1){
            return 1;
        }
        return i * factorial(i-1);
    }

    private static int sum(int i) {
        if(i == 1){
            return 1;
        }
        return i + sum(i-1);
    }

}
