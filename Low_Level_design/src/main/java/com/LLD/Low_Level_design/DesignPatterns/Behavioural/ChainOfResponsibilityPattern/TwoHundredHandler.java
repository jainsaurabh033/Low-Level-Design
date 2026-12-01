package com.LLD.Low_Level_design.DesignPatterns.Behavioural.ChainOfResponsibilityPattern;

public class TwoHundredHandler extends CashHandler{

    @Override
    public void dispense(int amount){

        int notes = amount / 200;
        int remaining = amount % 200;

        if(notes > 0){
            System.out.println("200 notes : " + notes);
        }

        if(remaining > 0 && nextHandler != null){
            nextHandler.dispense(remaining);
        }
    }
}
