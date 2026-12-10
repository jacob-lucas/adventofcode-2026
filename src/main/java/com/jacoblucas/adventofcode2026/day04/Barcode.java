package com.jacoblucas.adventofcode2026.day04;

public record Barcode(String str) {
    public static char UNKNOWN_COLOUR = '?';

    public int minInstructionSize() {
        int length = str.length();
        for (int i = 1; i <= length; i++) {
            if (isValid(str, i)) {
                return i;
            }
        }
        return length;
    }

    private static boolean isValid(String str, int i) {
        int length = str.length();

        for (int offset = 0; offset < i; offset++) {
            char expected = UNKNOWN_COLOUR;

            for (int j = offset; j < length; j += i) {
                char curr = str.charAt(j);
                if (curr == UNKNOWN_COLOUR) {
                    continue;
                }
                if (expected == UNKNOWN_COLOUR) {
                    expected = curr;
                } else if (expected != curr) {
                    return false;
                }
            }
        }
        return true;
    }
}
