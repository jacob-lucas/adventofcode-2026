package com.jacoblucas.adventofcode2026.day02;

import org.junit.jupiter.api.Test;

import static com.jacoblucas.adventofcode2026.day02.Waypoint.*;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class WaypointTest {
    @Test
    public void testOneAway() {
        assertThat(RED.distanceTo(ORANGE), is(1));
        assertThat(ORANGE.distanceTo(RED), is(1));
    }

    @Test
    public void testThreeAway() {
        assertThat(RED.distanceTo(GREEN), is(3));
        assertThat(GREEN.distanceTo(RED), is(3));
    }

    @Test
    public void testWrapAround() {
        assertThat(RED.distanceTo(RED), is(Waypoint.values().length));
        assertThat(RED.distanceTo(RED), is(Waypoint.values().length));
    }

    @Test
    public void testConstructorValidChar() {
        assertThat(Waypoint.of('r'), is(RED));
    }

    @Test()
    public void testConstructorInvalidChar() {
        IllegalArgumentException thrown = assertThrows(
                IllegalArgumentException.class,
                () -> Waypoint.of('x'));
        assertThat(thrown, is(notNullValue()));
    }
}
