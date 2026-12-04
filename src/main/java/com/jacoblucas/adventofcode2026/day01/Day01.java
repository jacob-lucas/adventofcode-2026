package com.jacoblucas.adventofcode2026.day01;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Day01 extends Day {
    private static List<Integer> input;

    public static void main(String[] args) throws IOException {
        input = InputReader.read("day01-input.txt")
                .stream()
                .map(Integer::valueOf)
                .collect(Collectors.toList());

        Day01 day01 = new Day01();
        day01.executeWithTimer(day01::part1);
        day01.executeWithTimer(day01::part2);
    }

    @Override
    public void part1() {
        List<Integer> mostCommon = Day01.nMostCommon(input, 3, Comparator.reverseOrder());
        System.out.println(mostCommon.get(0) * mostCommon.get(1) * mostCommon.get(2));
    }

    @Override
    public void part2() {
        List<Integer> mostCommon = Day01.nMostCommon(input, 3, Comparator.naturalOrder());
        System.out.println(mostCommon.get(0) * mostCommon.get(1) * mostCommon.get(2));
    }

    public static List<Integer> nMostCommon(final List<Integer> input, final int n, final Comparator<Integer> comparator) {
        Set<Map.Entry<Integer, Integer>> counts = input.stream()
                .collect(Collectors.groupingBy(i -> i, Collectors.summingInt(i -> 1)))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(comparator))
                .limit(n)
                .collect(Collectors.toSet());
        return counts.stream().map(Map.Entry::getKey).collect(Collectors.toList());
    }
}
