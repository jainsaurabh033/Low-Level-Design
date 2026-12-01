package com.LLD.Low_Level_design.DesignPatterns.Behavioural.ChainOfResponsibilityPattern;

public class HundredHandler extends CashHandler{

    @Override
    public void dispense(int amount){

        int notes = amount / 100;
        int remaining = amount % 100;

        if(notes > 0){
            System.out.println("100 notes : " + notes);
        }

        if(remaining > 0 && nextHandler != null){
            nextHandler.dispense(remaining);
        }
    }
}
