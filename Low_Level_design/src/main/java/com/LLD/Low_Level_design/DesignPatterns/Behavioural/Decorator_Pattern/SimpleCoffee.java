package com.LLD.Low_Level_design.DesignPatterns.Behavioural.Decorator_Pattern;

public class SimpleCoffee implements Coffee{
    @Override
    public double cost(){
        return 100;
    }

    @Override
    public String description(){
        return "Simple Coffee";
    }
}
