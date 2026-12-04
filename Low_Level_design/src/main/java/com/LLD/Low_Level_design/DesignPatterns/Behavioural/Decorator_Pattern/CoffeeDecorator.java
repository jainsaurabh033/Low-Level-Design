package com.LLD.Low_Level_design.DesignPatterns.Behavioural.Decorator_Pattern;

public abstract class CoffeeDecorator implements Coffee{
    protected Coffee coffee;

    CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }

    @Override
    public double cost(){
        return coffee.cost();
    }

    @Override
    public String description(){
        return coffee.description();
    }
}
