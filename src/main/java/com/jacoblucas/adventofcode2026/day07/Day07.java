package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;
import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day07 extends Day {
    private final List<Location> locations;

    public Day07(List<String> input) {
        locations = input.stream()
                .map(Location::parse)
                .map(Optional::get)
                .toList();
    }

    static void main() throws IOException {
        final List<String> input = InputReader.read("day07-input.txt");

        Day07 day07 = new Day07(input);
        day07.part1();
        day07.part2();
    }

    @Override
    public void part1() {
        // filter the list of locations to only those needed by SHOVEL
        Location shovel = findLocation("SHOVEL");
        Set<Location> shovelDependencies = new HashSet<>();
        Queue<String> shovelDependencyKeys = new ArrayDeque<>(shovel.getDependencyKeys());
        while (!shovelDependencyKeys.isEmpty()) {
            String locationKey = shovelDependencyKeys.poll();
            Location dependency = findLocation(locationKey);
            if (!shovelDependencies.contains(dependency)) {
                shovelDependencyKeys.addAll(dependency.getDependencyKeys());
                shovelDependencies.add(dependency);
            }
        }

        Map<String, Location> locationMap = shovelDependencies.stream()
                .collect(Collectors.toMap(
                        Location::getKey,
                        Function.identity()));

        Optional<IntPair> location = shovel.getLocation(locationMap);
        System.out.println(location);
    }

    @Override
    public void part2() {

    }

    public Location findLocation(final String key) {
        return locations.stream()
                .filter(l -> l.getKey().equals(key))
                .findFirst()
                .get();
    }
}
