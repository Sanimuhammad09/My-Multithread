package com.example.coffeeshop;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Singleton managing the coffee shop operations.
 */
public class CoffeeShop {

    private static final CoffeeShop INSTANCE = new CoffeeShop();

    private final OrderQueue orderQueue = new OrderQueue();
    private final Map<Long, OrderObserver> observers = new ConcurrentHashMap<>();

    private CoffeeShop() {
    }

    public static CoffeeShop getInstance() {
        return INSTANCE;
    }

    public void registerObserver(long orderId, OrderObserver observer) {
        observers.put(orderId, observer);
    }

    public void unregisterObserver(long orderId) {
        observers.remove(orderId);
    }

    public void placeOrder(Order order, OrderObserver observer) {
        registerObserver(order.getId(), observer);
        orderQueue.placeOrder(order);
        System.out.printf("[%s] %s placed %s (orderId=%d)%n",
                Thread.currentThread().getName(),
                order.getCustomerName(),
                order.getType(),
                order.getId());
    }

    public OrderQueue getOrderQueue() {
        return orderQueue;
    }

    public void notifyOrderReady(Order order, Coffee coffee) {
        OrderObserver observer = observers.get(order.getId());
        if (observer != null) {
            observer.onOrderReady(order, coffee);
            unregisterObserver(order.getId());
        }
    }
}

