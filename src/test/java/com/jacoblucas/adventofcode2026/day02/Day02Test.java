package com.jacoblucas.adventofcode2026.day02;

import org.junit.jupiter.api.Test;

import static com.jacoblucas.adventofcode2026.day02.Day02.*;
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

    @Test
    public void testMaxDistanceExample1() {
        assertThat(maxDistance("rybryb"), is(32));
    }

    @Test
    public void testMaxDistanceExample2() {
        assertThat(maxDistance("vrvbvg"), is(33));
    }

    @Test
    public void testMaxDistanceExample3() {
        assertThat(maxDistance("groovyyoyo"), is(55));
    }

    @Test
    public void testMaxDistanceExample4() {
        assertThat(maxDistance("roygbvroygbvroygbv"), is(103));
    }

    @Test
    public void testRearrange() {
        assertThat(rearrange("rybryb"), is("rrbbyy"));
        assertThat(rearrange("vrvbvg"), is("rvvvbg"));
    }
}
