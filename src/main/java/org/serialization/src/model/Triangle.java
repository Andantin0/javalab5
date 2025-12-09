package org.serialization.src.model;

public class Triangle extends Shape {
    private double a;
    private double b;
    private double c;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double calcArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c)); // формула Герона
    }

    @Override
    public void draw() {
        System.out.println("Drawing triangle of color " + shapeColor);
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(", sides=(%.2f, %.2f, %.2f), area=%.2f", a, b, c, calcArea());
    }
}
