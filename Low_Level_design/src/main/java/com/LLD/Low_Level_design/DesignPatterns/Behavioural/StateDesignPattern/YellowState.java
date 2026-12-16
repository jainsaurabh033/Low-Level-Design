package com.LLD.Low_Level_design.DesignPatterns.Behavioural.StateDesignPattern;

public class YellowState implements State{
    @Override
    public void next(TrafficLight context){
        System.out.println("Yellow -> Red");
        context.setState(new RedState());
    }
}
