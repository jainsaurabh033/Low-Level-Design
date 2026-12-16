package com.LLD.Low_Level_design.Application.vendingmachine;

import com.LLD.Low_Level_design.Application.vendingmachine.inventory.Inventory;
import com.LLD.Low_Level_design.Application.vendingmachine.state.IdleState;
import com.LLD.Low_Level_design.Application.vendingmachine.state.SoldOutState;
import com.LLD.Low_Level_design.Application.vendingmachine.state.VendingMachineState;

public class VendingMachine {
    private VendingMachineState state;
    private final Inventory inventory;

    private int balance;
    private String selectedProductCode;

    public VendingMachine(Inventory inventory){
        this.inventory = inventory;
        this.balance = 0;
        resetState();
    }

    // Delegate operations to the current state
    public void insertMoney(int amount){
        state.insertMoney(this, amount);
    }

    public void selectProduct(String code){
        state.selectProduct(this, code);
    }

    public void dispense(){
        state.dispense(this);
    }

    public void cancel(){
        state.cancel(this);
    }

    public void setState(VendingMachineState state){
        this.state = state;
    }

    public void resetState(){
        if(inventory.isEmpty()){
            state = new SoldOutState();
        }
        else{
            state = new IdleState();
        }
    }

    public String getCurrentState(){
        return state.getClass().getSimpleName();
    }

    public void addMoney(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Invalid Amount");
        }

        balance = Math.addExact(balance, amount);
    }

    public int getBalance(){
        return balance;
    }

    public int refundBalance(){
        int refund = balance;
        balance = 0;
        return refund;
    }

    public void deductMoney(int amount){
        if(amount <= 0 || amount > balance){
            throw new IllegalArgumentException("Invalid deduction");
        }

        balance -= amount;
    }

    public Inventory getInventory(){
        return inventory;
    }

    public String getSelectedProductCode(){
        return selectedProductCode;
    }

    public void setSelectedProductCode(String code) {
        this.selectedProductCode = code;
    }

    public void refill(String code, int quantity) {

        inventory.refill(code, quantity);

        if (state instanceof SoldOutState) {
            resetState();
        }
    }
}
