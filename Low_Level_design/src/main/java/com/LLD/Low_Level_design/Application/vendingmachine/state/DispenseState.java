package com.LLD.Low_Level_design.Application.vendingmachine.state;

import com.LLD.Low_Level_design.Application.vendingmachine.VendingMachine;
import com.LLD.Low_Level_design.Application.vendingmachine.model.Product;

public class DispenseState implements VendingMachineState{

    @Override
    public void insertMoney(VendingMachine machine, int amount){
        System.out.println("Please wait");
    }

    @Override
    public void selectProduct(VendingMachine machine, String code){
        System.out.println("Product already selected");
    }

    @Override
    public void dispense(VendingMachine machine){
        String code = machine.getSelectedProductCode();
        Product product = machine.getInventory().dispenseProduct(code);
        machine.deductMoney(product.getPrice());

        System.out.println("Dispensing: " + product.getName());

        int change = machine.refundBalance();

        System.out.println("Returning change: " + change);

        machine.setSelectedProductCode(null);

        machine.resetState();
    }

    @Override
    public void cancel(VendingMachine machine){
        System.out.println("Cannot cancel during dispensing");
    }
}
