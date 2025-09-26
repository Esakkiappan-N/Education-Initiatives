package com.example.designpatterns.behavioural.strategy;

public class ConcreteStrategyUpper implements Strategy {
    @Override
    public String apply(String input) {
        if (input == null) return "";
        return input.toUpperCase();
    }
}
