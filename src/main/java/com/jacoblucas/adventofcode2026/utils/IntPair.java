package com.jacoblucas.adventofcode2026.utils;

public record IntPair(int left, int right) {
    @Override public String toString() {
        return "(" + left + ", " + right + ")";
    }
}
