package com.itheima.demopractice;

import java.util.*;

public class Room {
    private List<Card> cards=new ArrayList<>();
    //初始化牌
    {
        String[] colors = {"♥","♠","♣","♦"};
        String[] numbers = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};

        for (String color : colors) {
            for (String number : numbers) {
                cards.add(new Card(number,color));
            }
        }
      Collections.addAll(cards, new Card("","Joker"), new Card("","Queue"));
        System.out.println(cards);
    }

    public void start() {

        //洗牌
        Collections.shuffle(cards);
        System.out.println(cards);

        //发牌
        Map<String, List<Card>> players= new HashMap<>();

        List<Card> p1=new ArrayList<>();
        players.put("小王",p1);
        List<Card> p2=new ArrayList<>();
        players.put("小六",p2);
        List<Card> p3=new ArrayList<>();
        players.put("小孙",p3);

        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);
            switch (i%3){
                case 0:
                    p1.add(card);
                    break;
                case 1:
                    p2.add(card);
                    break;
                case 2:
                    p3.add(card);
                    break;
            }
        }

        List<Card> lastcard=cards.subList(51,cards.size());
        players.put("底牌",lastcard);

        //抢地主(直接倒给玩家)
        p3.addAll(lastcard);

        //遍历
        for (Map.Entry<String, List<Card>> entry : players.entrySet()) {
            //获取键(玩家名字)和值(玩家牌)
            String name = entry.getKey();
            List<Card> card = entry.getValue();
            System.out.println(name+"的牌是："+card);
        }


    }
}
