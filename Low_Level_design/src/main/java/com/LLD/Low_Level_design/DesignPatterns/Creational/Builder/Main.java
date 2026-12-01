package com.LLD.Low_Level_design.DesignPatterns.Creational.Builder;

public class Main {
    public static void main(String[] args){
        User user = new User.Builder("Saurabh")
                .setAge(25)
                .setCity("Nagpur")
                .setProfession("Engineer")
                .setIsEmployed(true)
                .build();

        System.out.println(user);
    }
}
