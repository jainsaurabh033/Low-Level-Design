package com.LLD.Low_Level_design.Application.vendingmachine.model;

public class InventoryItem {
    private final Product product;
    private int quantity;

    public InventoryItem(Product product, int quantity){
        if(quantity < 0){
            throw new IllegalArgumentException("Invalid quantity");
        }

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct(){
        return product;
    }

    public int getQuantity(){
        return quantity;
    }

    public boolean isAvailable(){
        return quantity > 0;
    }

    public void reduceQuantity(){
        if(!isAvailable()){
            throw new IllegalStateException("Product out of Stock");
        }

        quantity--;
    }

    public void refill(int quantity){
        if(quantity <= 0){
            throw new IllegalArgumentException("Invalid refill quantity");
        }

        this.quantity = quantity;
    }
}
