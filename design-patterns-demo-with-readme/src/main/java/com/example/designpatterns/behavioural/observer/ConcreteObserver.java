package com.example.designpatterns.behavioural.observer;

import java.util.logging.Logger;

public class ConcreteObserver implements Observer {
    private static final Logger LOGGER = Logger.getLogger(ConcreteObserver.class.getName());
    private final String name;

    public ConcreteObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(String state) {
        LOGGER.info(() -> name + " received update: " + state);
    }

    @Override
    public String toString() {
        return "ConcreteObserver{" + name + '}';
    }
}
