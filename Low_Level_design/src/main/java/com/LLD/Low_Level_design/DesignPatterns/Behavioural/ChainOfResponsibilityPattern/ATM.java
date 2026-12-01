package com.LLD.Low_Level_design.DesignPatterns.Behavioural.ChainOfResponsibilityPattern;

public class ATM {

    private final CashHandler cashHandler;

    public ATM(){

        CashHandler fiveHundredHandler = new FiveHundredHandler();
        CashHandler twoHundredHandler = new TwoHundredHandler();
        CashHandler hundredHandler = new HundredHandler();

        fiveHundredHandler.setNextHandler(twoHundredHandler);
        twoHundredHandler.setNextHandler(hundredHandler);

        cashHandler = fiveHundredHandler;
    }

    public void withdraw(int amount){
        if(amount <= 0 || amount % 100 != 0){
            System.out.println("Invalid withdrawal amount");
            return;
        }

        cashHandler.dispense(amount);
    }
}
