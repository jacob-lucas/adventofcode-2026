package com.jacoblucas.adventofcode2026.day08;

import com.jacoblucas.adventofcode2026.Day;

public class Day08 extends Day {
    private final String seed;
    private final int start;
    private final int length;

    public Day08(String seed, int start, int length) {
        this.seed = seed;
        this.start = start;
        this.length = length;
    }

    static void main() {
        final String seed = "gsvckrtf";
        final int start = 1476;
        final int length = 16;

        Day08 day08 = new Day08(seed, start, length);
        day08.part1();
        day08.part2();
    }

    @Override
    public void part1() {
        System.out.println(getPassword(seed, start, length));
    }

    @Override
    public void part2() {

    }

    static String getPassword(final String seed, final int start, final int length) {
        int n = 1;
        String str = seed;
        while (str.length() < start + length) {
            str = step(n++, str);
        }
        return str.substring(start - 1, start + length - 1);
    }

    // On each step N (starting with N=1), find the N letters that start from the Nth letter in the string, and
    // copy those letters in the reverse order to the end of the string.
    static String step(int n, String str) {
        StringBuilder result = new StringBuilder(str);
        String substring = str.substring(n-1, n-1+n);
        for (int i = substring.length() - 1; i >= 0; i--) {
            result.append(substring.charAt(i));
        }
        return result.toString();
    }
}
