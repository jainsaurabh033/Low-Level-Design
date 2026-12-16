package com.LLD.Low_Level_design.Application.vendingmachine.state;

import com.LLD.Low_Level_design.Application.vendingmachine.VendingMachine;

public class SoldOutState implements VendingMachineState{

    @Override
    public void insertMoney(VendingMachine machine, int amount){
        System.out.println("Machine is sold out. Money rejected");
    }

    @Override
    public void selectProduct(VendingMachine machine, String code){
        System.out.println("Machine is sold out");
    }

    @Override
    public void dispense(VendingMachine machine){
        System.out.println("No products available");
    }

    @Override
    public void cancel(VendingMachine machine){
        System.out.println("Nothing to refund");
    }
}
