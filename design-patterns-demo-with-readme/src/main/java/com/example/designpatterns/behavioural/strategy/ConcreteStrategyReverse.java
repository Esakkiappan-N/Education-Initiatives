package com.example.designpatterns.behavioural.strategy;

public class ConcreteStrategyReverse implements Strategy {
    @Override
    public String apply(String input) {
        if (input == null) return "";
        return new StringBuilder(input).reverse().toString();
    }
}
