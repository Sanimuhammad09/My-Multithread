package com.example.coffeeshop;

public interface OrderObserver {

    void onOrderReady(Order order, Coffee preparedCoffee);
}

