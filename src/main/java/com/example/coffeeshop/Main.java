package com.example.coffeeshop;

import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        CoffeeShop coffeeShop = CoffeeShop.getInstance();

        // Start a few barista threads
        Thread barista1 = new Thread(new Barista("Alice", coffeeShop));
        Thread barista2 = new Thread(new Barista("Bob", coffeeShop));
        barista1.start();
        barista2.start();

        // Simulate multiple customers placing orders concurrently
        Thread c1 = new Thread(new Customer(
                "John",
                coffeeShop,
                CoffeeType.ESPRESSO,
                List.of(CoffeeFactory.AddOn.MILK)));

        Thread c2 = new Thread(new Customer(
                "Emily",
                coffeeShop,
                CoffeeType.LATTE,
                List.of(CoffeeFactory.AddOn.SUGAR)));

        Thread c3 = new Thread(new Customer(
                "Michael",
                coffeeShop,
                CoffeeType.CAPPUCCINO,
                List.of(CoffeeFactory.AddOn.MILK, CoffeeFactory.AddOn.SUGAR)));

        Thread c4 = new Thread(new Customer(
                "Sarah",
                coffeeShop,
                CoffeeType.ESPRESSO,
                List.of()));

        c1.start();
        c2.start();
        c3.start();
        c4.start();

        // Wait for all customers to finish their simulated activity
        c1.join();
        c2.join();
        c3.join();
        c4.join();

        // Give baristas a little time to finish up any remaining orders
        Thread.sleep(2000);

        // Stop baristas
        barista1.interrupt();
        barista2.interrupt();

        barista1.join();
        barista2.join();

        System.out.println("Coffee shop simulation finished.");
    }
}

