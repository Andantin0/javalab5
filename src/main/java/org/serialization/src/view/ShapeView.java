package org.serialization.src.view;

import org.serialization.src.model.Shape;

import java.util.List;

public class ShapeView {
    public void displayShapes(List<Shape> shapes) {
        for (Shape s : shapes) {
            System.out.println(s);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayError(String error) {
        System.err.println(error);
    }

    public void displaySeparator() {
        System.out.println("\n" + "=".repeat(60));
    }

    public void displayHeader(String header) {
        System.out.println("\n=== " + header + " ===");
    }
}
