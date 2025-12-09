package org.example;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LongestLineFinder {

    private String path;

    public LongestLineFinder(String path) {
        this.path = path;
    }

    public String search() throws IOException {
        String maxLine = "";
        int maxWords = -1;

        try (Scanner sc = new Scanner(new File(path))) {

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                int amount = line.isEmpty() ? 0 : line.split("\\s+").length;

                if (amount > maxWords) {
                    maxWords = amount;
                    maxLine = line;
                }
            }

        } catch (IOException e) {
            System.out.println("Cannot read file: " + path);
        }

        return maxLine;
    }

    public void setPath(String newPath) {
        this.path = newPath;
    }

    public String getPath() {
        return path;
    }
}
