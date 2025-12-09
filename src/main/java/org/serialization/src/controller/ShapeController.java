package org.serialization.src.controller;

import org.serialization.src.model.Shape;
import org.serialization.src.model.ShapeSerializer;
import org.serialization.src.view.ShapeView;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class ShapeController {
    private List<Shape> shapes;
    private ShapeView view;

    public ShapeController(List<Shape> shapes, ShapeView view) {
        this.shapes = shapes;
        this.view = view;
    }

    public void showAllShapes() {
        view.displayShapes(shapes);
    }

    public void showTotalArea() {
        double total = shapes.stream().mapToDouble(Shape::calcArea).sum();
        view.displayMessage("Total area of all shapes: " + total);
    }

    public void showAreaByType(Class<?> type) {
        double total = shapes.stream()
                .filter(s -> s.getClass() == type)
                .mapToDouble(Shape::calcArea)
                .sum();
        view.displayMessage("Total area of " + type.getSimpleName() + "s: " + total);
    }

    public void sortByArea() {
        shapes.sort(Comparator.comparingDouble(Shape::calcArea));
        view.displayMessage("Shapes sorted by area:");
        showAllShapes();
    }

    public void sortByColor() {
        shapes.sort(Comparator.comparing(Shape::getShapeColor));
        view.displayMessage("Shapes sorted by color:");
        showAllShapes();
    }

    public void saveToFile(String filename) {
        try {
            ShapeSerializer.saveShapes(shapes, filename);
            view.displayMessage("✓ Успішно збережено " + shapes.size() + " фігур у файл " + filename);
        } catch (IOException e) {
            view.displayError("✗ Помилка при збереженні у файл: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try {
            List<Shape> loadedShapes = ShapeSerializer.loadShapes(filename);
            shapes.clear();
            shapes.addAll(loadedShapes);
            view.displayMessage("✓ Успішно завантажено " + shapes.size() + " фігур з файлу " + filename);
        } catch (IOException e) {
            view.displayError("✗ Помилка при завантаженні з файлу: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            view.displayError("✗ Помилка: клас не знайдено - " + e.getMessage());
        }
    }

    public int getShapesCount() {
        return shapes.size();
    }
}
