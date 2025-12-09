package org.example;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        System.out.print("File for max-length line search: ");
        String textFile = input.nextLine();

        LongestLineFinder lFinder = new LongestLineFinder(textFile);
        String longest = lFinder.search();
        System.out.println("Line with the most words: " + longest);


        System.out.print("Output file for encoded text: ");
        String encryptedFile = input.nextLine();

        ShiftEncoder encoder = new ShiftEncoder(2, new FileOutputStream(encryptedFile));
        encoder.encodeFromConsole();

        ShiftDecoder decoder = new ShiftDecoder(2, new FileInputStream(encryptedFile));
        String decoded = decoder.readDecoded();
        System.out.println("Decoded result: " + decoded);


        System.out.println("\nHTML tag count overview:");
        URL page = new URL("https://en.wikipedia.org/wiki/Main_Page");
        TagCounter.printByFrequency(page);
    }
}
