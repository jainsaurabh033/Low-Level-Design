package com.LLD.Low_Level_design.Application.vendingmachine.state;

import com.LLD.Low_Level_design.Application.vendingmachine.VendingMachine;

public interface VendingMachineState {
    void insertMoney(VendingMachine machine, int amount);
    void selectProduct(VendingMachine machine, String code);
    void dispense(VendingMachine machine);
    void cancel(VendingMachine machine);
}
