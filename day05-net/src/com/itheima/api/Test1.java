package com.itheima.api;

import java.math.BigDecimal;

public class Test1 {
    public static void main(String[] args) {
        //String共享性，但修改时，性能差
        //推荐使用StringBuilder来拼接字符串。StringBuilder线程不安全，但性能高
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append(i);
        }
        System.out.println(sb);
        //转换为String
        System.out.println(sb.toString());

        //Double失真问题
        double a = 0.1;
        double b = 0.2;
        System.out.println(a+b);

        //BigDecimal解决浮点数精度丢失问题（失真问题）
        //把小数包装成BigDecimal对象,必须使用pulic static BigDecimal(String val)字符串构造方法才能解决浮点数精度丢失问题
        BigDecimal a1 = BigDecimal.valueOf(0.1);//静态方法valueOf方便转换为字符串
        BigDecimal b1 = BigDecimal.valueOf(0.2);
        BigDecimal c1 = a1.add(b1);//加法
        //转回 double类型
        System.out.println(c1.doubleValue());

        //BigDecimal算除法
        BigDecimal a2 = BigDecimal.valueOf(0.1);
        BigDecimal b2 = BigDecimal.valueOf(0.2);
        BigDecimal c2 = a2.divide(b2,2,BigDecimal.ROUND_HALF_UP);//2表示保留2位小数，ROUND_HALF_UP表示四舍五入
        System.out.println(c2);
    }
}
