package com.example.coffeeshop;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee delegate) {
        super(delegate);
    }

    @Override
    public String getDescription() {
        return delegate.getDescription() + ", milk";
    }

    @Override
    public double getCost() {
        return delegate.getCost() + 0.5;
    }
}

