package com.example.designpatterns.creational.factory;

public interface Creator {
    Product create(String type);
    Product createWithTransientFailure(String type); // may throw to simulate transient failure
}
