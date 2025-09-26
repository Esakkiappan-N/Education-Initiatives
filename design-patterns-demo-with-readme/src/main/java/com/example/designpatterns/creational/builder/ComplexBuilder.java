package com.example.designpatterns.creational.builder;

public interface ComplexBuilder {
    ComplexBuilder withPartA(String a);
    ComplexBuilder withPartB(int b);
    ComplexBuilder withOptionalPart(String opt);
    ComplexObject build();
}
