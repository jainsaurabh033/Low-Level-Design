package com.LLD.Low_Level_design.DesignPatterns.Behavioural.Decorator_Pattern;

public class Main {
    public static void main(String[] args){
        Coffee coffee = new SimpleCoffee();
        CoffeeDecorator coffeeWithMilk = new MilkDecorator(coffee);
        CoffeeDecorator coffeeWithSugar = new SugarDecorator(coffee);


        System.out.println(coffeeWithMilk.description());
        System.out.println(coffeeWithMilk.cost());

        System.out.println("----------------------");

        System.out.println(coffeeWithSugar.description());
        System.out.println(coffeeWithSugar.cost());
    }
}
