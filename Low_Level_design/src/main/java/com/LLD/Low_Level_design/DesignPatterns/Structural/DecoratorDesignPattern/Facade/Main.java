package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Facade;

public class Main {
    public static void main(String[] args){
        InventoryService inventoryService = new InventoryService();
        PaymentService paymentService = new PaymentService();
        ShippingService shippingService = new ShippingService();
        NotificationService notificationService = new NotificationService();
        OrderFacade orderFacade = new OrderFacade(inventoryService, paymentService, shippingService, notificationService);
        orderFacade.placeOrder();
    }
}
