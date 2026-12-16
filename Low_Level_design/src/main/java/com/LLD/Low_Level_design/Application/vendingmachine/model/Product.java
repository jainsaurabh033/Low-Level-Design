package com.LLD.Low_Level_design.Application.vendingmachine.model;

public class Product {
    private final String code;
    private final String name;
    private final int price;

    public Product(String code, String name, int price){
        if(price <= 0){
            throw new IllegalArgumentException("Invalid price");
        }

        this.code = code;
        this.name = name;
        this.price = price;
    }

    public String getCode(){
        return code;
    }

    public String getName(){
        return name;
    }

    public int getPrice(){
        return price;
    }
}
