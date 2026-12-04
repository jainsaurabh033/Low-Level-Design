package com.LLD.Low_Level_design.DesignPatterns.Behavioural.Decorator_Pattern;

public class MilkDecorator extends CoffeeDecorator{
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    public double cost(){
        return coffee.cost() + 100;
    }

    public String description(){
        return coffee.description() + " + Milk";
    }
}
