package com.itheima.demo1map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;

public class MapDemo2 {
    public static void main(String[] args) {
        Map<String,Integer> map = new HashMap<>();
        //添加元素
        map.put("张三", 18);
        map.put("小王", 19);
        map.put("小六", 17);
        map.put("李四", 20);
        map.put("王二", 21);
        map.put("孙七", 22);
        System.out.println(map);

        //遍历方式一：键找值
        Set<String> keys=map.keySet();
        System.out.println(keys);
        for(String key : keys){
            Integer value = map.get(key);
            System.out.println(key + ":" +value);
        }

        System.out.println("--------------------------------");

        //遍历方式二：键值对
        Set<Map.Entry<String,Integer>> entries = map.entrySet();
        System.out.println(entries);
        for(Map.Entry<String,Integer> entry : entries){
            String key = entry.getKey();
            Integer value = entry.getValue();
            System.out.println(key+ ":" +  value);
        }

        System.out.println("--------------------------------");

        //遍历方式三：Lambda表达式
        map.forEach(new BiConsumer<String, Integer>() {
            @Override
            public void accept(String key, Integer value) {
                System.out.println(key + ":" + value);
            }
        });
        //简化为Lambda表达式
        map.forEach((key,value)->{
            System.out.println(key + ":" + value);
        });
    }
}
