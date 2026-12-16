package com.LLD.Low_Level_design.DesignPatterns.Behavioural.StateDesignPattern;

public class GreenState implements State{

    @Override
    public void next(TrafficLight context){
        System.out.println("Green -> Yellow");
        context.setState(new YellowState());
    }
}
