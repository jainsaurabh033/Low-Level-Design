package com.LLD.Low_Level_design.Application.vendingmachine;

import com.LLD.Low_Level_design.Application.vendingmachine.inventory.Inventory;
import com.LLD.Low_Level_design.Application.vendingmachine.model.Product;

public class Main {
    public static void main(String[] args){

        // 1. Create products

        Product coke = new Product("A1", "Coke", 4000);
        Product chips = new Product("A2", "Chips", 2000);
        Product water = new Product("A3", "Water", 1500);

        // 2. Create inventroy

        Inventory inventory = new Inventory();

        inventory.addProduct(coke, 5);
        inventory.addProduct(chips, 3);
        inventory.addProduct(water,4);

        // 3. Create vending machine

        VendingMachine machine = new VendingMachine(inventory);

        inventory.displayProducts();

        // 4. Insert money
        machine.insertMoney(5000);

        // 5. Select Product
        machine.selectProduct("A1");

        //6. Dispense product
        machine.dispense();

        // 7. Verify final state
        System.out.println("Current state: " + machine.getCurrentState());
        System.out.println("Remaining Coke Stock: " + inventory.getItem("A1").getQuantity());
    }
}
