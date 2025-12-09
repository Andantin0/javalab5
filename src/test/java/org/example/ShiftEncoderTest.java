package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ShiftEncoderTest {

    @TempDir
    Path temp;

    @Test
    void bytesAreShiftedCorrectly() throws IOException {
        Path out = temp.resolve("out.bin");

        try (ShiftEncoder enc = new ShiftEncoder(3, new FileOutputStream(out.toFile()))) {
            enc.write('X');
            enc.write('Y');
            enc.write('Z');
        }

        byte[] res = Files.readAllBytes(out);
        assertArrayEquals(new byte[]{'X' + 3, 'Y' + 3, 'Z' + 3}, res);
    }

    @Test
    void shiftWrapsAroundByteRange() throws IOException {
        Path f = temp.resolve("wrap.bin");

        try (ShiftEncoder enc = new ShiftEncoder(10, new FileOutputStream(f.toFile()))) {
            enc.write(250);
        }

        byte[] stored = Files.readAllBytes(f);
        assertEquals((250 + 10) & 0xFF, stored[0]);
    }

    @Test
    void modifyingShiftChangesFutureOutput() throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ShiftEncoder enc = new ShiftEncoder(4, buffer);

        enc.write(20);     // 20 + 4 = 24
        enc.changeShift(1);
        enc.write(20);     // 20 + 1 = 21

        assertArrayEquals(new byte[]{24, 21}, buffer.toByteArray());
    }

    @Test
    void zeroShiftLeavesOriginalValue() throws IOException {
        ByteArrayOutputStream buff = new ByteArrayOutputStream();

        try (ShiftEncoder enc = new ShiftEncoder(0, buff)) {
            enc.write('Q');
        }

        assertEquals('Q', buff.toByteArray()[0]);
    }
}
