package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SingleReferenceLocation extends Location {
    private final IntPair reference;
    private final String referenceKey;

    public SingleReferenceLocation(String str, IntPair reference, String referenceKey) {
        this.raw = str;
        this.key = str.split(" ")[0];
        this.reference = reference;
        this.referenceKey = referenceKey;
    }

    @Override
    public Optional<IntPair> getLocation(Map<String, Location> locationMap) {
        System.out.println("Getting location for key: " + key);
        Location referenceLocation = locationMap.get(referenceKey);
        if (referenceLocation == null) {
            return Optional.empty();
        } else {
            IntPair referenceLocationCoordinates = referenceLocation.getLocation(locationMap).get();
            IntPair coordinates = new IntPair(
                    referenceLocationCoordinates.left() + reference.left(),
                    referenceLocationCoordinates.right() + reference.right());
            if (!locationMap.containsKey(key)) {
                locationMap.put(key, this);
            }
            this.coordinates = Optional.of(coordinates);
            return Optional.of(coordinates);
        }
    }

    @Override
    public List<String> getDependencyKeys() {
        return List.of(referenceKey);
    }
}
