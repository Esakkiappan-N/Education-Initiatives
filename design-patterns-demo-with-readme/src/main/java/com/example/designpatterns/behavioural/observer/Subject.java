package com.example.designpatterns.behavioural.observer;

public interface Subject {
    void register(Observer o);
    void unregister(Observer o);
    void notifyObservers();
    String getState();
}
