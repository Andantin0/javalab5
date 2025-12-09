package org.example;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ShiftDecoder extends FilterInputStream {

    private int shiftVal;

    public ShiftDecoder(int offset, InputStream source) {
        super(source);
        this.shiftVal = offset;
    }

    @Override
    public int read() throws IOException {
        int received = in.read();
        if (received == -1) {
            return -1;
        }
        return (received - shiftVal) & 0xFF;
    }

    public String readDecoded() {
        StringBuilder outText = new StringBuilder();
        int ch;

        try {
            while ((ch = read()) != -1) {
                outText.append((char) ch);
            }
        } catch (IOException ex) {
            System.err.println("Decoding error: " + ex.getMessage());
        }

        return outText.toString();
    }
}
