package com.jacoblucas.adventofcode2026.day02;

import java.util.stream.Stream;

public enum Waypoint {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    private final char character;

    Waypoint(final char character) {
        this.character = character;
    }

    public static Waypoint of(final char ch) {
        return Stream.of(Waypoint.values())
                .filter(w -> w.character == ch)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid waypoint: " + ch));

    }

    public char getCharacter() {
        return character;
    }

    public int distanceTo(Waypoint other) {
        if (this == other) {
            return Waypoint.values().length;
        }
        return Math.max(this.ordinal(), other.ordinal()) - Math.min(this.ordinal(), other.ordinal());
    }
}
