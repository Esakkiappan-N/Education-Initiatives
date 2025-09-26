package com.example.designpatterns.structural.adapter;

public class Adaptee {
    public String specificRequest(String data) {
        // imagine this is a legacy method we can't change
        return "adaptee-result:" + data;
    }
}
