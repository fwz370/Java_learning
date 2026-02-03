package com.itheima.demopractice;

import java.util.*;

public class MapTest {
    public static void main(String[] args) {
       calc();
    }

    private static void calc() {
        List<String> locaction = new ArrayList<>();
        String[] names ={"北京","上海","广州","深圳"};
        Random random = new Random();
        for (int i = 0; i < 80; i++) {
            int index = random.nextInt(names.length);
            locaction.add(names[index]);
        }
        System.out.println(locaction);

        //统计出现的次数
        Map<String,Integer> map = new HashMap<>();
        //遍历集合
        for (String loc : locaction) {
            if(map.containsKey(loc)){
                Integer value = map.get(loc);
                map.put(loc,value+1);
            }else{
                map.put(loc,1);
            }
        }

        System.out.println(map);
    }
}
