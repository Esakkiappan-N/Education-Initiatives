package com.example.designpatterns.creational.builder;

public class ConcreteComplexBuilder implements ComplexBuilder {
    private String a;
    private int b;
    private String opt;

    @Override
    public ConcreteComplexBuilder withPartA(String a) {
        this.a = a;
        return this;
    }

    @Override
    public ConcreteComplexBuilder withPartB(int b) {
        this.b = b;
        return this;
    }

    @Override
    public ConcreteComplexBuilder withOptionalPart(String opt) {
        this.opt = opt;
        return this;
    }

    @Override
    public ComplexObject build() {
        if (a == null || a.isBlank()) throw new IllegalStateException("partA is mandatory");
        return new ComplexObject(a, b, opt);
    }
}
