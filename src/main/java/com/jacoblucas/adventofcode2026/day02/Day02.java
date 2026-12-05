package com.jacoblucas.adventofcode2026.day02;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;

import java.io.IOException;

public class Day02 extends Day {
    static String program;

    static void main() throws IOException {
        program = InputReader.read("day02-input.txt").getFirst();

        Day02 day02 = new Day02();
        day02.part1();
    }

    @Override
    public void part1() {
        System.out.println(distanceTravelled(program));
    }

    @Override
    public void part2() {

    }

    public static int distanceTravelled(final String program) {
        int pos = 0;
        int distance = 0;

        for (char c : program.toCharArray()) {
            Waypoint target = Waypoint.of(c);
            Waypoint curr = Waypoint.values()[pos];
            if (target == curr) {
                distance += Waypoint.values().length;
            } else {
                if (target.ordinal() < curr.ordinal()) {
                    distance += target.ordinal() + Waypoint.values().length - curr.ordinal();
                } else {
                    distance += target.ordinal() - curr.ordinal();
                }
                pos = target.ordinal();
            }
        }

        return distance;
    }
}
