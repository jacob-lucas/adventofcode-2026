package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class BetweenReferenceLocation extends Location {
    private final String leftReferenceKey;
    private final String rightReferenceKey;

    public BetweenReferenceLocation(String str) {
        this.raw = str;
        String[] parts = str.split(" ");
        this.key = parts[0];
        this.leftReferenceKey = parts[3];
        this.rightReferenceKey = parts[5];
    }

    @Override
    public Optional<IntPair> getLocation(Map<String, Location> locationMap) {
        System.out.println("Getting location for key: " + key);
        Location left = locationMap.get(leftReferenceKey);
        Location right = locationMap.get(rightReferenceKey);

        Optional<IntPair> leftCoordinates = left.getLocation(locationMap);
        Optional<IntPair> rightCoordinates = right.getLocation(locationMap);

        if (leftCoordinates.isEmpty() || rightCoordinates.isEmpty()) {
            return Optional.empty();
        } else {
            // halfway between coordinates
            IntPair coordinates = new IntPair(
                    getHalfWay(leftCoordinates.get().left(), rightCoordinates.get().left()),
                    getHalfWay(leftCoordinates.get().right(), rightCoordinates.get().right()));
            if (!locationMap.containsKey(key)) {
                locationMap.put(key, this);
            }
            this.coordinates = Optional.of(coordinates);
            return Optional.of(coordinates);
        }
    }

    @Override
    public List<String> getDependencyKeys() {
        return List.of(leftReferenceKey, rightReferenceKey);
    }

    private int getHalfWay(int left, int right) {
        int min = Math.min(left, right);
        int max = Math.max(left, right);
        return min + (max - min) / 2;
    }
}
