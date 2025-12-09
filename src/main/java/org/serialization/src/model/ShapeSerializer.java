package org.serialization.src.model;

import java.io.*;
import java.util.List;

public class ShapeSerializer {
    public static void saveShapes(List<Shape> shapes, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(shapes);
            System.out.println("Успішно збережено " + shapes.size() + " фігур у файл " + filename);
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Shape> loadShapes(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            List<Shape> shapes = (List<Shape>) ois.readObject();
            System.out.println("Успішно завантажено " + shapes.size() + " фігур з файлу " + filename);
            return shapes;
        }
    }
}