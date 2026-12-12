package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ExactLocation extends Location {
    private final IntPair coordinates;

    public ExactLocation(String str, IntPair coordinates) {
        this.raw = str;
        this.key = str.split(" ")[0];
        this.coordinates = coordinates;
    }

    @Override
    public Optional<IntPair> getLocation(final Map<String, Location> locationMap) {
        System.out.println("Getting location for key: " + key);
        if (!locationMap.containsKey(key)) {
            locationMap.put(key, this);
        }
        super.coordinates = Optional.of(coordinates);
        return Optional.of(coordinates);
    }

    @Override
    public List<String> getDependencyKeys() {
        return List.of();
    }
}
