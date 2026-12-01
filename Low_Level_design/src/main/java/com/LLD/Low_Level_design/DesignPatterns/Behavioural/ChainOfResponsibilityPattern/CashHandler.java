package com.LLD.Low_Level_design.DesignPatterns.Behavioural.ChainOfResponsibilityPattern;

public abstract class CashHandler {

    protected CashHandler nextHandler;

    public void setNextHandler(CashHandler nextHandler){
        this.nextHandler = nextHandler;
    }

    public abstract void dispense(int amount);
}
