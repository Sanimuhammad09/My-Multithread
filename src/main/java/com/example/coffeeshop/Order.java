package com.example.coffeeshop;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class Order {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);

    private final long id;
    private final String customerName;
    private final CoffeeType type;
    private final List<CoffeeFactory.AddOn> addOns;
    private final Instant createdAt;

    public Order(String customerName, CoffeeType type, List<CoffeeFactory.AddOn> addOns) {
        this.id = ID_GENERATOR.getAndIncrement();
        this.customerName = customerName;
        this.type = type;
        this.addOns = List.copyOf(addOns);
        this.createdAt = Instant.now();
    }

    public long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public CoffeeType getType() {
        return type;
    }

    public List<CoffeeFactory.AddOn> getAddOns() {
        return addOns;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", type=" + type +
                ", addOns=" + addOns +
                ", createdAt=" + createdAt +
                '}';
    }
}

