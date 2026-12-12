package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public abstract class Location {
    protected String key;
    protected String raw;
    protected Optional<IntPair> coordinates;

    public abstract Optional<IntPair> getLocation(final Map<String, Location> locationMap);

    public abstract List<String> getDependencyKeys();

    public static Optional<Location> parse(final String str) {
        String[] parts = str.split(" ");
        if (str.contains(" at ")) {
            String[] coords = parts[3].split(",");
            int left = Integer.parseInt(coords[0]);
            int right = Integer.parseInt(coords[1]);
            return Optional.of(new ExactLocation(str, new IntPair(left, right)));
        } else if (str.contains(" from ")) {
            String[] coords = parts[2].split(",");
            int left = Integer.parseInt(coords[0]);
            int right = Integer.parseInt(coords[1]);
            String referenceKey = parts[4];
            return Optional.of(new SingleReferenceLocation(str, new IntPair(left, right), referenceKey));
        } else if (str.contains(" between ")) {
            return Optional.of(new BetweenReferenceLocation(str));
        }
        return Optional.empty();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Location location)) return false;
        return Objects.equals(raw, location.raw);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(raw);
    }

    @Override
    public String toString() {
        return raw;
    }

    public String getKey() {
        return key;
    }

    public Optional<IntPair> getCoordinates() {
        return coordinates;
    }
}
