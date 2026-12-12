package com.jacoblucas.adventofcode2026.day08;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day08Test {
    @Test
    public void testGetPassword() {
        assertThat(Day08.getPassword("abcde", 60, 8), is("dceacbed"));
    }

    @Test
    public void testStep1() {
        assertThat(Day08.step(1, "abcde"), is("abcdea"));
    }

    @Test
    public void testStep2() {
        assertThat(Day08.step(2, "abcdea"), is("abcdeacb"));
    }

    @Test
    public void testStep6() {
        assertThat(Day08.step(6, "abcdeacbedccaedebcae"), is("abcdeacbedccaedebcaecdebca"));
    }
}
