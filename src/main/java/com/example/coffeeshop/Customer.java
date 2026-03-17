package com.example.coffeeshop;

import java.util.List;
import java.util.Random;

/**
 * Customer represented as a thread that places an order and waits for notification.
 */
public class Customer implements Runnable, OrderObserver {

    private final String name;
    private final CoffeeShop coffeeShop;
    private final CoffeeType type;
    private final List<CoffeeFactory.AddOn> addOns;
    private final Random random = new Random();

    public Customer(String name,
                    CoffeeShop coffeeShop,
                    CoffeeType type,
                    List<CoffeeFactory.AddOn> addOns) {
        this.name = name;
        this.coffeeShop = coffeeShop;
        this.type = type;
        this.addOns = addOns;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Customer-" + name);
        try {
            // Simulate thinking time before placing order
            Thread.sleep(random.nextInt(1000));

            Order order = new Order(name, type, addOns);
            coffeeShop.placeOrder(order, this);

            // After placing the order, the customer thread can continue doing other work.
            // For this simple demo, we just wait a bit to keep the thread alive.
            Thread.sleep(2000 + random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.printf("[%s] Leaving the coffee shop.%n", Thread.currentThread().getName());
    }

    @Override
    public void onOrderReady(Order order, Coffee preparedCoffee) {
        System.out.printf("[%s] Received %s (orderId=%d, cost=%.2f)%n",
                Thread.currentThread().getName(),
                preparedCoffee.getDescription(),
                order.getId(),
                preparedCoffee.getCost());
    }
}

