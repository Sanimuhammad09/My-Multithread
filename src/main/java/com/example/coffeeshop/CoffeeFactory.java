package com.example.coffeeshop;

import java.util.List;

public class CoffeeFactory {

    public enum AddOn {
        MILK,
        SUGAR
    }

    public static Coffee createCoffee(CoffeeType type, List<AddOn> addOns) {
        Coffee base = switch (type) {
            case ESPRESSO -> new SimpleCoffee();
            case LATTE -> new SimpleCoffee();
            case CAPPUCCINO -> new SimpleCoffee();
        };

        Coffee withAddOns = base;
        if (addOns != null) {
            for (AddOn addOn : addOns) {
                switch (addOn) {
                    case MILK -> withAddOns = new MilkDecorator(withAddOns);
                    case SUGAR -> withAddOns = new SugarDecorator(withAddOns);
                    default -> {
                    }
                }
            }
        }
        return withAddOns;
    }
}

