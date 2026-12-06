package com.jacoblucas.adventofcode2026.day03;

import com.jacoblucas.adventofcode2026.utils.InputReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static com.jacoblucas.adventofcode2026.day03.Day03.getMaxSquareSize;
import static com.jacoblucas.adventofcode2026.day03.Day03.toMap;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day03Test {
    private static char[][] TEST_MAP;

    @BeforeEach
    public void setup() throws IOException {
        List<String> input = InputReader.readFile("src/test/resources/", "day03-test-input.txt");
        TEST_MAP = toMap(input);
    }

    @Test
    public void testGetSquareCount() {
        assertThat(Day03.getSquareCount(TEST_MAP), is(30));
    }

    @Test
    public void testGetMaxSquareSize() {
        assertThat(getMaxSquareSize(-1, 0, TEST_MAP), is(0));
        assertThat(getMaxSquareSize(0, 0, TEST_MAP), is(5));
        assertThat(getMaxSquareSize(2, 1, TEST_MAP), is(3));
        assertThat(getMaxSquareSize(4, 1, TEST_MAP), is(0));
        assertThat(getMaxSquareSize(1, 4, TEST_MAP), is(0));
    }
}
