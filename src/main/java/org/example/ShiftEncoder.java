package org.example;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Scanner;

public class ShiftEncoder extends FilterOutputStream {

    private int shift;

    public ShiftEncoder(int shiftAmount, OutputStream target) {
        super(target);
        this.shift = shiftAmount;
    }

    @Override
    public void write(int data) throws IOException {
        int transformed = (data + shift) & 0xFF;
        out.write(transformed);
    }

    public void changeShift(int value) {
        this.shift = value;
    }

    public void encodeFromConsole() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to encode: ");
        String text = sc.nextLine();

        try {
            for (byte b : text.getBytes()) {
                write(b);
            }
        } catch (IOException e) {
            System.err.println("Failed to write encoded bytes: " + e.getMessage());
        }
    }
}
