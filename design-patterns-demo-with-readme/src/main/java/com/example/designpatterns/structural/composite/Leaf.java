package com.example.designpatterns.structural.composite;

public class Leaf implements Component {
    private final String name;

    public Leaf(String name) {
        this.name = name;
    }

    @Override
    public String render(String indent) {
        return indent + "- " + name + "\n";
    }
}
