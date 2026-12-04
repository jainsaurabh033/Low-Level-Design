package com.LLD.Low_Level_design.DesignPatterns.Behavioural.Decorator_Pattern;

public class SugarDecorator extends CoffeeDecorator{
    SugarDecorator(Coffee coffee){
        super(coffee);
    }

    @Override
    public double cost(){
        return coffee.cost() + 200;
    }

    @Override
    public String description(){
        return coffee.description() + " + sugar";
    }
}
