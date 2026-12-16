package com.LLD.Low_Level_design.DesignPatterns.Behavioural.StateDesignPattern;

public class RedState implements  State{

    @Override
    public void next(TrafficLight context){
        System.out.println("Red -> Green");
        context.setState(new GreenState());
    }
}
