package com.itheima.demo1map;

import java.util.HashMap;
import java.util.Map;

public class MapDemo1 {
    public static void main(String[] args) {

        //Map接口的实现类包括HashMap、LinkedHashMap、TreeMap
        //HashMap集合特点：无序，可重复，无索引
        //LinkedHashMap集合特点：有序，不重复，无索引
        //TreeMap集合特点：排序，不重复，无索引
        Map<String,Integer> map = new HashMap<>();
        //添加元素
        map.put("张三", 18);
        map.put("小王", 19);
        map.put("小六", 17);
        System.out.println(map);

        //获取元素
        System.out.println(map.get("小王"));

        //修改元素
        map.put("小王", 20);
        System.out.println(map);

        //删除元素,返回被删除的元素
        System.out.println(map.remove("小王"));
        System.out.println(map);

        //判断元素是否存在
        System.out.println(map.containsKey("小王"));
        System.out.println(map.containsValue(18));

        //判断集合是否为空
        System.out.println(map.isEmpty());

        //获取集合的长度
        System.out.println(map.size());

        //遍历集合
        for(String key : map.keySet()){
            System.out.println(key + ":" + map.get(key));
        }

        //清空集合
        map.clear();
        System.out.println(map);
    }


}
