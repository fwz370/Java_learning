package com.itheima.demo6_lock;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private String cardID;
    private double balance;
    private final Lock lk =new ReentrantLock();//final是为了保护锁对象

    public void drawMoney(double drawAmount){
        String name = Thread.currentThread().getName();
        lk.lock();//上锁
        try {
            if(balance>=drawAmount){
                System.out.println(name+ "取钱成功，吐出钞票：" + drawAmount);
                balance -= drawAmount;
                System.out.println(name + "余额为：" + balance);
            }else{
                System.out.println(name+ "取钱失败，余额不足！");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lk.unlock();//解锁
        }
    }
}
