package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter;

public class RazorpayAdapter implements PaymentProcessor{

    private final RazorpayGateway razorpayGateway;

    public RazorpayAdapter(RazorpayGateway razorpayGateway) {
        this.razorpayGateway = razorpayGateway;
    }

    @Override
    public void pay(double amount){
        razorpayGateway.makePayment(amount);
    }
}
