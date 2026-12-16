package com.LLD.Low_Level_design.DesignPatterns.Behavioural.StateDesignPattern;

public class TrafficLight {
    private State state;

    public TrafficLight(){
        state = new RedState();
    }

    public void setState(State state){
        this.state = state;
    }

    public void next(){
        state.next(this);
    }
}
