package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LongestLineFinderTest {

    @TempDir
    Path tmp;

    @Test
    void detectsLineWithMostWords() throws IOException {
        Path f = tmp.resolve("sample.txt");
        Files.writeString(f,
                "Tiny\n" +
                        "This line contains far more separate words than the others\n" +
                        "Another medium length line\n");

        LongestLineFinder tool = new LongestLineFinder(f.toString());
        String longest = tool.search();

        assertEquals("This line contains far more separate words than the others", longest);
    }

    @Test
    void worksWithSingleLineFiles() throws IOException {
        Path single = tmp.resolve("one.txt");
        Files.writeString(single, "Solo entry");

        LongestLineFinder tool = new LongestLineFinder(single.toString());

        assertEquals("Solo entry", tool.search());
    }

    @Test
    void returnsFirstLineIfWordCountsMatch() throws IOException {
        Path f = tmp.resolve("eq.txt");
        Files.writeString(f,
                "Alpha beta\n" +
                        "Gamma delta\n" +
                        "Sigma kappa\n");

        LongestLineFinder tool = new LongestLineFinder(f.toString());

        assertEquals("Alpha beta", tool.search());
    }

    @Test
    void getterSetterWorkProperly() {
        LongestLineFinder lf = new LongestLineFinder("initial.txt");

        assertEquals("initial.txt", lf.getPath());
        lf.setPath("changed.txt");
        assertEquals("changed.txt", lf.getPath());
    }
}
