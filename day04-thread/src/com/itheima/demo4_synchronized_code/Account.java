package com.itheima.demo4_synchronized_code;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private String cardID;
    private double balance;

    public void drawMoney(double drawAmount){
        String name = Thread.currentThread().getName();
        //锁对象必须保证唯一,对于实例方法锁this，对于静态方法锁当前类.class
        synchronized (this) {
            if(balance>=drawAmount){
                System.out.println(name+ "取钱成功，吐出钞票：" + drawAmount);
                balance -= drawAmount;
                System.out.println(name + "余额为：" + balance);
            }else{
                System.out.println(name+ "取钱失败，余额不足！");
            }
        }
    }
}
