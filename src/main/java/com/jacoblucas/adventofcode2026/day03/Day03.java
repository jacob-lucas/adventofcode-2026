package com.jacoblucas.adventofcode2026.day03;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;
import com.jacoblucas.adventofcode2026.utils.IntPair;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day03 extends Day {
    static char TREE = '#';
    static char[][] MAP;

    static void main() throws IOException {
        List<String> input = InputReader.read("day03-input.txt");
        MAP = toMap(input);

        Day03 day03 = new Day03();
        day03.part1();
        day03.part2();
    }

    static char[][] toMap(final List<String> input) {
        char[][] map = new char[input.size()][input.getFirst().length()];
        for (int i = 0; i < input.size(); i++) {
            map[i] = input.get(i).toCharArray();
        }
        return map;
    }

    @Override
    public void part1() {
        int squareCount = getSquareCount(MAP);
        System.out.println(squareCount);
    }

    static int getSquareCount(char[][] map) {
        int squareCount = 0;
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] == TREE) {
                    // explore
                    int maxSquareSize = getMaxSquareSize(i, j, map);
                    for (int k = 1; k < maxSquareSize; k++) {
                        IntPair topLeft = new IntPair(i, j);
                        IntPair topRight = new IntPair(i, j + k);
                        IntPair bottomLeft = new IntPair(i + k, j);
                        IntPair bottomRight = new IntPair(i + k, j + k);
                        if (isTreeSquare(topLeft, topRight, bottomLeft, bottomRight, map)) {
                            squareCount++;
                        }
                    }
                }
            }
        }
        return squareCount;
    }

    static int getMaxSquareSize(int i, int j, char[][] map) {
        if (i >= 0 && i < map.length - 1 && j >= 0 && j < map[i].length - 1) {
            return Math.min(map[i].length - i, map.length - j);
        }
        return 0;
    }

    // (L,R) . . (L,R)
    //   .         .
    //   .         .
    // (L,R) . . (L,R)
    private static boolean isTreeSquare(IntPair topLeft, IntPair topRight, IntPair bottomLeft, IntPair bottomRight, char[][] map) {
        boolean allCornersAreTrees =
                map[topLeft.left()][topLeft.right()] == TREE &&
                map[topRight.left()][topRight.right()] == TREE &&
                map[bottomLeft.left()][bottomLeft.right()] == TREE &&
                map[bottomRight.left()][bottomRight.right()] == TREE;

        boolean allSidesAreEqual =
                topRight.left() - topLeft.left() == bottomRight.left() - bottomLeft.left() &&
                bottomRight.right() - topRight.right() == bottomLeft.right() - topLeft.right();

        return allCornersAreTrees && allSidesAreEqual;
    }

    @Override
    public void part2() {
        System.out.println(getRotatedSquareCount(MAP));
    }

    static int getRotatedSquareCount(char[][] map) {
        int squareCount = 0;

        Set<IntPair> trees = new HashSet<>();
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j] == TREE) {
                    trees.add(new IntPair(i, j));
                }
            }
        }

        // for every pair of trees
        // figure out the step, turn it, and find the other two corners
        for (IntPair a : trees) {
            for (IntPair b : trees) {
                if (a == b) {
                    continue;
                }

                int down = b.left() - a.left();
                int across = b.right() - a.right();
                int turnedDown = across * -1;
                IntPair c = new IntPair(b.left() + turnedDown, b.right() + down);
                IntPair d =  new IntPair(a.left() + turnedDown, a.right() + down);
                if (trees.contains(c) && trees.contains(d)) {
                    squareCount++;
                }
            }
        }

        return squareCount / 4;
    }
}
