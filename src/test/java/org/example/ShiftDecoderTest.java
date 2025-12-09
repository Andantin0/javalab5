package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ShiftDecoderTest {

    @TempDir
    Path tmp;

    @Test
    void decoderRestoresShiftedBytes() throws IOException {
        Path encoded = tmp.resolve("abc.bin");
        Files.write(encoded, new byte[]{68, 69, 70}); // A,B,C shifted by +3

        try (ShiftDecoder dec = new ShiftDecoder(3, new FileInputStream(encoded.toFile()))) {
            assertEquals('A', dec.read());
            assertEquals('B', dec.read());
            assertEquals('C', dec.read());
        }
    }

    @Test
    void fullStringIsDecodedCorrectly() throws IOException {
        Path p = tmp.resolve("hello.bin");
        Files.write(p, new byte[]{72 + 3, 69 + 3, 76 + 3, 76 + 3, 79 + 3}); // HELLO shifted

        try (ShiftDecoder dec = new ShiftDecoder(3, new FileInputStream(p.toFile()))) {
            assertEquals("HELLO", dec.readDecoded());
        }
    }

    @Test
    void decodingEmptyFileGivesEmptyText() throws IOException {
        Path empty = tmp.resolve("empty.dat");
        Files.write(empty, new byte[0]);

        try (ShiftDecoder dec = new ShiftDecoder(7, new FileInputStream(empty.toFile()))) {
            assertEquals("", dec.readDecoded());
        }
    }

    @Test
    void readReturnsMinusOneAfterEnd() throws IOException {
        Path p = tmp.resolve("one.dat");
        Files.write(p, new byte[]{99});

        try (ShiftDecoder dec = new ShiftDecoder(1, new FileInputStream(p.toFile()))) {
            dec.read();
            assertEquals(-1, dec.read());
        }
    }
}
