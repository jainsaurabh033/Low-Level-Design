package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.Main;

import com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.PaymentProcessor;

public class OrderService {

    private final PaymentProcessor paymentProcessor;

    public OrderService(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void placeOrder(double amount){
        paymentProcessor.pay(amount);
    }
}
