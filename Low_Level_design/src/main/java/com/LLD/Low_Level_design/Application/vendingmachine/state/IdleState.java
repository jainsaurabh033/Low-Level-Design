package com.LLD.Low_Level_design.Application.vendingmachine.state;

import com.LLD.Low_Level_design.Application.vendingmachine.VendingMachine;

public class IdleState implements VendingMachineState {
    @Override
    public void insertMoney(VendingMachine machine, int amount){
        machine.addMoney(amount);

        System.out.println("Money accepted: " + amount);

        machine.setState(new HasMoneyState());
    }

    @Override
    public void selectProduct(VendingMachine machine, String code){
        System.out.println("Insert money first");
    }

    @Override
    public void dispense(VendingMachine machine){
        System.out.println("No product selected");
    }

    @Override
    public void cancel(VendingMachine machine){
        System.out.println("Nothing to refund");
    }
}
