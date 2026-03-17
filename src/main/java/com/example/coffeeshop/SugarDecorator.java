package com.example.coffeeshop;

public class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee delegate) {
        super(delegate);
    }

    @Override
    public String getDescription() {
        return delegate.getDescription() + ", sugar";
    }

    @Override
    public double getCost() {
        return delegate.getCost() + 0.2;
    }
}

