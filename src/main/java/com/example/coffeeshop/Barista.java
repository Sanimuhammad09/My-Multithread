package com.example.coffeeshop;

import java.util.Random;

/**
 * Barista thread that continuously takes orders from the queue and prepares them.
 */
public class Barista implements Runnable {

    private final String name;
    private final CoffeeShop coffeeShop;
    private final Random random = new Random();

    public Barista(String name, CoffeeShop coffeeShop) {
        this.name = name;
        this.coffeeShop = coffeeShop;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Barista-" + name);
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Order order = coffeeShop.getOrderQueue().takeOrder();
                System.out.printf("[%s] Preparing order %d for %s (%s)%n",
                        Thread.currentThread().getName(),
                        order.getId(),
                        order.getCustomerName(),
                        order.getType());

                // Simulate preparation time
                Thread.sleep(500 + random.nextInt(1000));

                Coffee coffee = CoffeeFactory.createCoffee(order.getType(), order.getAddOns());
                System.out.printf("[%s] Finished order %d for %s%n",
                        Thread.currentThread().getName(),
                        order.getId(),
                        order.getCustomerName());

                coffeeShop.notifyOrderReady(order, coffee);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.printf("[%s] Stopping.%n", Thread.currentThread().getName());
    }
}

