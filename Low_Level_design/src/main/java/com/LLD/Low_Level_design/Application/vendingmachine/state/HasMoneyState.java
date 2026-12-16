package com.LLD.Low_Level_design.Application.vendingmachine.state;

import com.LLD.Low_Level_design.Application.vendingmachine.VendingMachine;
import com.LLD.Low_Level_design.Application.vendingmachine.model.InventoryItem;

public class HasMoneyState implements VendingMachineState{

    @Override
    public void insertMoney(VendingMachine machine, int amount){
        machine.addMoney(amount);

        System.out.println("Current balance: " + machine.getBalance());

    }

    @Override
    public void selectProduct(VendingMachine machine, String code){
        InventoryItem item;

        try{
            item = machine.getInventory().getItem(code);
        }
        catch(IllegalArgumentException e){
            System.out.println("Invalid product code");
            return;
        }

        if(!item.isAvailable()){
            System.out.println("Product out of stock");
            return;
        }

        int price = item.getProduct().getPrice();

        if(machine.getBalance() < price){
            System.out.println("Insufficient balance. Insert "
            + (price - machine.getBalance()) + " more paise");

            return;
        }

        machine.setSelectedProductCode(code);
        machine.setState(new DispenseState());
        System.out.println("Product selected succesfully");
    }

    @Override
    public void dispense(VendingMachine machine) {
        System.out.println("Select a product first");
    }

    @Override
    public void cancel(VendingMachine machine) {
        int refund = machine.refundBalance();

        System.out.println("Refund: " + refund);

        machine.setSelectedProductCode(null);

        machine.resetState();
    }
}
