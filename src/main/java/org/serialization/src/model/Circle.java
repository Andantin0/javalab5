package org.serialization.src.model;

public class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing circle of color " + shapeColor);
    }

    @Override
    public String toString() {
        return super.toString() + ", radius=" + radius + ", area=" + calcArea();
    }
}
