package com.example.designpatterns.structural.adapter;

public class Adapter implements Target {
    private final Adaptee adaptee;

    public Adapter(Adaptee a) {
        this.adaptee = a;
    }

    @Override
    public String request(String input) {
        // adapt to adaptee interface
        String raw = adaptee.specificRequest(input);
        return "Adapted -> " + raw.toUpperCase();
    }
}
