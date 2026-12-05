package com.jacoblucas.adventofcode2026.day02;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import static com.jacoblucas.adventofcode2026.day02.Waypoint.*;

public class Day02 extends Day {
    static String program;

    static void main() throws IOException {
        program = InputReader.read("day02-input.txt").getFirst();

        Day02 day02 = new Day02();
        day02.part1();
        day02.part2();
    }

    @Override
    public void part1() {
        System.out.println(distanceTravelled(program));
    }

    @Override
    public void part2() {
        System.out.println(maxDistance(program));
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

    public static int maxDistance(final String program) {
        // all r's, then all v's, then all b's, ...
        String rearranged = rearrange(program);
        return distanceTravelled(rearranged);
    }

    static String rearrange(final String program) {
        final char[] programChars = new char[program.length()];
        final Queue<Waypoint> waypoints = new ArrayDeque<>(List.of(RED, VIOLET, BLUE, GREEN, YELLOW, ORANGE));

        final Map<Waypoint, Long> counts = program.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Waypoint::of, Collectors.counting()));

        int pos = 0;
        while (!waypoints.isEmpty()) {
            final Waypoint current = waypoints.poll();
            for (long i = 0; i < counts.getOrDefault(current, 0L); i++) {
                programChars[pos++] = current.getCharacter();
            }
        }

        return new String(programChars);
    }
}
