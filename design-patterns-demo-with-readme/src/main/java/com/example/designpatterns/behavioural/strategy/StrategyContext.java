package com.example.designpatterns.behavioural.strategy;

public class StrategyContext {
    private Strategy strategy;

    public StrategyContext(Strategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(Strategy s) {
        if (s == null) throw new IllegalArgumentException("Strategy cannot be null");
        this.strategy = s;
    }

    public String execute(String input) {
        return strategy.apply(input);
    }
}
