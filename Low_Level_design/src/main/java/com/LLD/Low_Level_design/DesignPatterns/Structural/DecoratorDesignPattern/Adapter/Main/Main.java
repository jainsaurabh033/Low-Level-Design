package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.Main;

import com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.PaymentProcessor;
import com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.RazorpayAdapter;
import com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Adapter.RazorpayGateway;

public class Main {
    public static void main(String[] args){

        RazorpayGateway gateway = new RazorpayGateway();

        PaymentProcessor processor = new RazorpayAdapter(gateway);

        OrderService orderService = new OrderService(processor);

        orderService.placeOrder(1000);
    }
}
