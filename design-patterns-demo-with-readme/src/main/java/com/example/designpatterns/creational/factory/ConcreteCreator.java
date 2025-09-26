package com.example.designpatterns.creational.factory;

import java.util.Random;

public class ConcreteCreator implements Creator {
    private final Random rnd = new Random();

    @Override
    public Product create(String type) {
        if ("A".equalsIgnoreCase(type)) return new ConcreteProductA();
        if ("B".equalsIgnoreCase(type)) return new ConcreteProductB();
        throw new IllegalArgumentException("Unknown product type: " + type);
    }

    @Override
    public Product createWithTransientFailure(String type) {
        // Simulate a transient failure 50% of the time
        if (rnd.nextBoolean()) {
            throw new RuntimeException("Transient creation failure (simulated)");
        }
        return create(type);
    }
}
