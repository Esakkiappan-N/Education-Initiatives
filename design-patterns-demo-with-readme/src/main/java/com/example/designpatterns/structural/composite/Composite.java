package com.example.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Composite implements Component {
    private final String name;
    private final List<Component> children = new ArrayList<>();

    public Composite(String name) {
        this.name = name;
    }

    public void add(Component c) {
        children.add(c);
    }

    public void remove(Component c) {
        children.remove(c);
    }

    @Override
    public String render(String indent) {
        StringBuilder sb = new StringBuilder();
        sb.append(indent).append("+ ").append(name).append("\n");
        for (Component c : children) {
            sb.append(c.render(indent + "  "));
        }
        return sb.toString();
    }
}
