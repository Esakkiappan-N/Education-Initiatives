package com.example.designpatterns.behavioural.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class ConcreteSubject implements Subject {
    private static final Logger LOGGER = Logger.getLogger(ConcreteSubject.class.getName());
    private final List<Observer> observers = new ArrayList<>();
    private String state;

    @Override
    public synchronized void register(Observer o) {
        if (o == null) throw new IllegalArgumentException("Observer cannot be null");
        observers.add(o);
        LOGGER.info("Registered observer: " + o);
    }

    @Override
    public synchronized void unregister(Observer o) {
        observers.remove(o);
        LOGGER.info("Unregistered observer: " + o);
    }

    @Override
    public synchronized void notifyObservers() {
        for (Observer o : new ArrayList<>(observers)) {
            try {
                o.update(state);
            } catch (Exception e) {
                LOGGER.warning("Observer update failed: " + e.getMessage());
            }
        }
    }

    @Override
    public String getState() {
        return state;
    }

    public synchronized void setState(String state) {
        this.state = state;
        LOGGER.info("Subject state changed to: " + state);
        notifyObservers();
    }
}
