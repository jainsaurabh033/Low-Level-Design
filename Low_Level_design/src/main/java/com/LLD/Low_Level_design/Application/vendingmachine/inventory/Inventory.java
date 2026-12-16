package com.LLD.Low_Level_design.Application.vendingmachine.inventory;

import com.LLD.Low_Level_design.Application.vendingmachine.model.InventoryItem;
import com.LLD.Low_Level_design.Application.vendingmachine.model.Product;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private final Map<String, InventoryItem> items = new HashMap<>();

    public void addProduct(Product product, int quantity){
        if(items.containsKey(product.getCode())){
            throw new IllegalArgumentException("Product code already exists");
        }

        items.put(product.getCode(), new InventoryItem(product, quantity));
    }

    public InventoryItem getItem(String code){
        InventoryItem item = items.get(code);

        if(item == null){
            throw new IllegalArgumentException("Invalid product code");
        }

        return item;
    }

    public boolean isAvailable(String code){
        return getItem(code).isAvailable();
    }

    public Product dispenseProduct(String code){
        InventoryItem item = getItem(code);
        item.reduceQuantity();
        return item.getProduct();
    }

    public void refill(String code, int quantity){
        getItem(code).refill(quantity);
    }

    public boolean isEmpty(){
        return items.values().stream().noneMatch(InventoryItem::isAvailable);
    }

    public void displayProducts(){
        for(InventoryItem item : items.values()){
            Product product = item.getProduct();

            System.out.println(product.getCode() + " | " + product.getName() + " | " + product.getPrice() +
                    " paise | Stock: " + item.getQuantity());
        }
    }
}
