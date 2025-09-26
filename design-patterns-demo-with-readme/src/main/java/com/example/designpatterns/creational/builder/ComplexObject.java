package com.example.designpatterns.creational.builder;

public class ComplexObject {
    private final String partA;
    private final int partB;
    private final String optional;

    public ComplexObject(String partA, int partB, String optional) {
        this.partA = partA;
        this.partB = partB;
        this.optional = optional;
    }

    @Override
    public String toString() {
        return "ComplexObject{" +
                "partA='" + partA + '\'' +
                ", partB=" + partB +
                ", optional='" + optional + '\'' +
                '}';
    }
}
