package com.itheima.demo1exception;


public class ExceptionDemo1 {
    public static void main(String[] args) {
        //运行时异常的示例
        //show();

        //抛出异常和捕获异常的示例
        System.out.println("程序启动...");
        try {
            System.out.println(div(1,0));
            System.out.println("底层方法执行成功");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("底层方法执行失败");
        }
        System.out.println("程序结束...");

    }

    public static int div(int x,int y) throws Exception {
        if(y==0){
            throw new  Exception("除数不能为0");
        }
        return x/y;
    }

    public static void show(){
        int[] arr ={1,2,3};
        System.out.println(arr[3]);//属于运行时异常，继承了RuntimeException，是数组越界异常
    }
}
