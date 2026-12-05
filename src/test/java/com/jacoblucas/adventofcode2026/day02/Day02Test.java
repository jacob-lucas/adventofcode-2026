package com.jacoblucas.adventofcode2026.day02;

import org.junit.jupiter.api.Test;

import static com.jacoblucas.adventofcode2026.day02.Day02.distanceTravelled;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day02Test {
    @Test
    public void testExample0() {
        assertThat(distanceTravelled("obbvb"), is(16));
    }

    @Test
    public void testExample1() {
        assertThat(distanceTravelled("roygbv"), is(11));
    }

    @Test
    public void testExample2() {
        assertThat(distanceTravelled("vbgyor"), is(30));
    }

    @Test
    public void testExample3() {
        assertThat(distanceTravelled("vvvvvv"), is(35));
    }
}
