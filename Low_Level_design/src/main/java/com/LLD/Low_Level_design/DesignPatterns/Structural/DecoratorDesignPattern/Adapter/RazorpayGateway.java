package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter;

public class RazorpayGateway {
    public void makePayment(double amount){
        System.out.println("Payment through Razorpay: " + amount);
    }
}
