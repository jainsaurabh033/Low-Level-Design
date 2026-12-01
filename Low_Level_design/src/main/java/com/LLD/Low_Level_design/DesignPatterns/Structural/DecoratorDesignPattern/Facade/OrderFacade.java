package com.LLD.Low_Level_design.DesignPatterns.Structural.DecoratorDesignPattern.Facade;

public class OrderFacade {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final ShippingService shippingService;
    private final NotificationService notificationService;

    public OrderFacade(InventoryService inventoryService, PaymentService paymentService, ShippingService shippingService, NotificationService notificationService){
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.shippingService = shippingService;
        this.notificationService = notificationService;
    }

    public void placeOrder(){
        inventoryService.checkStock();
        paymentService.processPayment();
        shippingService.shipOrder();
        notificationService.sendNotification();
    }
}
