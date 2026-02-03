package com.itheima.demo5_synchronized_method;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private String cardID;
    private double balance;

    public synchronized void drawMoney(double drawAmount){
        String name = Thread.currentThread().getName();
        if(balance>=drawAmount){
            System.out.println(name+ "取钱成功，吐出钞票：" + drawAmount);
            balance -= drawAmount;
            System.out.println(name + "余额为：" + balance);
        }else{
            System.out.println(name+ "取钱失败，余额不足！");
        }
    }
}
