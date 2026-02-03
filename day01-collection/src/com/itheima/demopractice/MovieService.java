package com.itheima.demopractice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieService {

    //2.准备集合对象，存储电影对象
    private static List<Movie> movies = new ArrayList<>();
    private static Scanner sc =new Scanner(System.in);

    public void start() {
        while (true){
            //1.准备操作界面
            System.out.println("---------电影管理系统---------");
            System.out.println("1.添加电影");
            System.out.println("2.查询电影");
            System.out.println("3.修改电影");
            System.out.println("4.删除明星");
            System.out.println("5.退出系统");
            System.out.println("6.显示所有电影");

            System.out.println("请输入操作命令");
            String command = sc.next();
            switch (command) {
                case "1":
                    addMovie();
                    break;
                case "2":
                    queryMovie();
                    break;
                case "3":
                    //updateMovie();
                    break;
                case "4":
                    deleteStar();
                    break;
                case "5":
                    System.out.println("退出系统");
                    return;
                case "6":
                    showAllmovies();
                    break;
                default:
                    System.out.println("输入有误，请重新输入");
            }
        }
    }

    private void showAllmovies() {
        System.out.println("显示所有电影");
        for(Movie movie : movies){
            System.out.println(movie);
        }
    }

    private void deleteStar() {
        System.out.println("删除明星");

        System.out.println("请输入要删除的明星名称：");
        String name = sc.next();
        for (int i = 0; i < movies.size(); i++) {
            if(movies.get(i).getActor().contains(name)){
                movies.remove(i);
                System.out.println("删除成功");
                i--;
            }
        }
        showAllmovies();
    }


    private void addMovie() {

        System.out.println("添加电影");

        //1.创建电影对象,封装电影信息
        Movie movie = new Movie();

        //2.给电影对象注入数据

        System.out.println("请输入电影名称：");
        movie.setName(sc.next());
        System.out.println("请输入电影评分：");
        movie.setScore(sc.nextDouble());
        System.out.println("请输入电影主演：");
        movie.setActor(sc.next());
        System.out.println("请输入电影价格：");
        movie.setPrice(sc.nextDouble());

        //3.将电影对象添加到集合中
        movies.add(movie);
        System.out.println("添加成功");
    }

    private void queryMovie() {
        System.out.println("查询电影");
        System.out.println("请输入查询电影的名称：");
        String name = sc.next();
        Movie movie = queryMovieByName(name);
        if (movie != null) {
            System.out.println(movie);
        } else {
            System.out.println("没有找到该电影");
        }

    }

    //根据名称查询电影对象返回
    private Movie queryMovieByName(String name) {
        for (Movie movie : movies) {
            if (movie.getName().equals(name)) {
                return movie;
            }
        }
        return null;
    }
}
