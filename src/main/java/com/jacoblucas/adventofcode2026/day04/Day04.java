package com.jacoblucas.adventofcode2026.day04;

import com.jacoblucas.adventofcode2026.Day;
import com.jacoblucas.adventofcode2026.utils.InputReader;

import java.io.IOException;
import java.util.List;

public class Day04 extends Day {
    private final List<Barcode> barcodes;

    public Day04(List<Barcode> input) {
        this.barcodes = input;
    }

    static void main() throws IOException {
        final List<Barcode> input = InputReader.read("day04-input.txt").stream()
                .map(Barcode::new)
                .toList();

        Day04 day04 = new Day04(input);
        day04.part1();
        day04.part2();
    }

    @Override
    public void part1() {
        int total = 0;
        for (final Barcode barcode : barcodes) {
            total += barcode.minInstructionSize();
        }
        System.out.println(total);
    }

    @Override
    public void part2() {
        StringBuilder joinedBarcode = new StringBuilder();
        for (final Barcode barcode : barcodes) {
            joinedBarcode.append(barcode.str());
        }
        Barcode joined =  new Barcode(joinedBarcode.toString());
        System.out.println(joined.minInstructionSize());
    }
}
