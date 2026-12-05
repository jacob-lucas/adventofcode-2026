package com.jacoblucas.adventofcode2026.day01;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day01Test {
    private final int[] testList = new int[]{
            57,
            57,
            55,
            57,
            76,
            78,
            57,
            45,
            43,
            78,
            43,
            76,
            43,
            78,
            57,
            45,
            57,
            76,
            43,
            43,
            76};

    private final List<Integer> testIntList = Arrays.stream(testList).boxed().toList();

    @Test
    public void testThreeMostCommon() {
        assertThat(Day01.nMostCommon(testIntList, 3, Comparator.reverseOrder()), is(List.of(76, 43, 57)));
    }
}
