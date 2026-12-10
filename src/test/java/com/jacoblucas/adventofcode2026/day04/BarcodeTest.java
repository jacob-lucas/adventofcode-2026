package com.jacoblucas.adventofcode2026.day04;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class BarcodeTest {
    @Test
    public void testExamples() {
        assertThat(new Barcode("rgbrgbrgbr").minInstructionSize(), is(3));
        assertThat(new Barcode("?rv").minInstructionSize(), is(2));
        assertThat(new Barcode("o??v???y").minInstructionSize(), is(5));
        assertThat(new Barcode("??bg?v??").minInstructionSize(), is(4));
        assertThat(new Barcode("??b?????").minInstructionSize(), is(1));
        assertThat(new Barcode("???").minInstructionSize(), is(1));
    }
}
