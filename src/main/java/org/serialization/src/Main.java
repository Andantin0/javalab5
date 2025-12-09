package org.serialization.src;

import org.serialization.src.controller.ShapeController;
import org.serialization.src.model.*;
import org.serialization.src.model.Shape;
import org.serialization.src.view.ShapeView;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle("Red", 3, 4));
        shapes.add(new Circle("Blue", 5));
        shapes.add(new Triangle("Green", 3, 4, 5));
        shapes.add(new Rectangle("Yellow", 2, 8));
        shapes.add(new Circle("Red", 3));
        shapes.add(new Triangle("Blue", 7, 8, 9));
        shapes.add(new Rectangle("Green", 4, 4));
        shapes.add(new Circle("Yellow", 2));
        shapes.add(new Triangle("Red", 5, 5, 6));
        shapes.add(new Rectangle("Blue", 5, 2));

        ShapeView view = new ShapeView();
        ShapeController controller = new ShapeController(shapes, view);

        view.displayHeader("All Shapes");
        controller.showAllShapes();

        view.displayHeader("Total Area");
        controller.showTotalArea();

        view.displayHeader("Area by Type");
        controller.showAreaByType(Rectangle.class);
        controller.showAreaByType(Circle.class);
        controller.showAreaByType(Triangle.class);

        view.displayHeader("Sorted by Area");
        controller.sortByArea();

        view.displayHeader("Sorted by Color");
        controller.sortByColor();



        view.displaySeparator();
        view.displayHeader("Серіалізація");


        String filename = "shapes.dat";
        controller.saveToFile(filename);

        view.displayMessage("Фігур у пам'яті: " + controller.getShapesCount());

        view.displayMessage("\n--- Завантаження з файлу ---");
        controller.loadFromFile(filename);

        view.displayHeader("Завантажені фігури з файлу");
        controller.showAllShapes();

        view.displayMessage("\nПеревірка цілісності даних:");
        controller.showTotalArea();
    }
}