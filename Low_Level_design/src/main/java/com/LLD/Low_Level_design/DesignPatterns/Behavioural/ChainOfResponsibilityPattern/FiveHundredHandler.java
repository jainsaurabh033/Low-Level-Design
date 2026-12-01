package com.LLD.Low_Level_design.DesignPatterns.Behavioural.ChainOfResponsibilityPattern;

public class FiveHundredHandler extends CashHandler{

    @Override
    public void dispense(int amount){

        int notes = amount / 500;
        int remaining = amount % 500;

        if(notes > 0){
            System.out.println("500 notes: " + notes);
        }

        if(remaining > 0 && nextHandler != null){
            nextHandler.dispense(remaining);
        }
    }
}
