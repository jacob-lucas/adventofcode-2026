package com.jacoblucas.adventofcode2026.day07;

import com.jacoblucas.adventofcode2026.utils.IntPair;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class LocationTest {
    @Test
    public void testParseExactLocation() {
        String raw = "A is at 10606,13707";
        Location parsed = Location.parse(raw).get();
        IntPair coordinates = new IntPair(10606, 13707);
        ExactLocation expected = new ExactLocation(raw, coordinates);

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("A"));
        assertThat(expected.getLocation(new HashMap<>()).get(), is(coordinates));
    }

    @Test
    public void testParseSingleReferenceLocationUnknown() {
        String raw = "B is +17,-161 from A";
        Location parsed = Location.parse(raw).get();
        SingleReferenceLocation expected = new SingleReferenceLocation(raw, new IntPair(17,-161), "A");

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("B"));
        assertThat(expected.getLocation(new HashMap<>()), is(Optional.empty()));
    }

    @Test
    public void testParseSingleReferenceLocationKnown() {
        String raw = "B is +17,-161 from A";
        Location parsed = Location.parse(raw).get();
        SingleReferenceLocation expected = new SingleReferenceLocation(raw, new IntPair(17,-161), "A");

        HashMap<String, Location> locationMap = new HashMap<>();
        locationMap.put("A", new ExactLocation("A", new IntPair(10606, 13707)));

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("B"));
        assertThat(expected.getLocation(locationMap).get(), is(new IntPair(10606 + 17, 13707 - 161)));
    }

    @Test
    public void testParseBetweenReferenceLocationUnknownLeft() {
        String raw = "SHOVEL is between F and C";
        Location parsed = Location.parse(raw).get();
        BetweenReferenceLocation expected = new BetweenReferenceLocation(raw);


        HashMap<String, Location> locationMap = new HashMap<>();
        locationMap.put("F", new ExactLocation("F", new IntPair(10606, 13707)));

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("SHOVEL"));
        assertThat(expected.getLocation(locationMap), is(Optional.empty()));
    }

    @Test
    public void testParseBetweenReferenceLocationUnknownRight() {
        String raw = "SHOVEL is between F and C";
        Location parsed = Location.parse(raw).get();
        BetweenReferenceLocation expected = new BetweenReferenceLocation(raw);


        HashMap<String, Location> locationMap = new HashMap<>();
        locationMap.put("C", new ExactLocation("C", new IntPair(10606, 13707)));

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("SHOVEL"));
        assertThat(expected.getLocation(locationMap), is(Optional.empty()));
    }

    @Test
    public void testParseBetweenReferenceLocationKnown() {
        String raw = "SHOVEL is between F and C";
        Location parsed = Location.parse(raw).get();
        BetweenReferenceLocation expected = new BetweenReferenceLocation(raw);


        HashMap<String, Location> locationMap = new HashMap<>();
        locationMap.put("F", new ExactLocation("F", new IntPair(9960,13817)));
        locationMap.put("C", new ExactLocation("C", new IntPair(10410,13777)));

        assertThat(parsed, is(expected));
        assertThat(expected.key, is("SHOVEL"));
        assertThat(expected.getLocation(locationMap).get(), is(new IntPair(10185,13797)));
    }

    @Test
    public void testMemoizeLocations() {
        final List<String> input = List.of(
                "A is at 10606,13707",
                "B is +17,-161 from A",
                "C is -91,+60 from D",
                "E is at 10379,13888",
                "G is +0,-0 from H",
                "SHOVEL is between F and C",
                "F is at 9960,13817",
                "D is between E and B");

        final List<Location> parsed = input.stream()
                .map(Location::parse)
                .map(Optional::get)
                .toList();

        final Location shovel = parsed.stream()
                .filter(l -> l.getKey().equals("SHOVEL"))
                .findFirst()
                .get();

        Map<String, Location> locationMap = parsed.stream()
                .collect(Collectors.toMap(
                        Location::getKey,
                        Function.identity()));

        Optional<IntPair> location = shovel.getLocation(locationMap);
        System.out.println(location);

        assertThat(locationMap.get("F").getCoordinates().get(), is(new IntPair(9960,13817)));
        assertThat(locationMap.get("E").getCoordinates().get(), is(new IntPair(10379,13888)));
        assertThat(locationMap.get("A").getCoordinates().get(), is(new IntPair(10606,13707)));
        assertThat(locationMap.get("B").getCoordinates().get(), is(new IntPair(10623,13546)));
        assertThat(locationMap.get("D").getCoordinates().get(), is(new IntPair(10501,13717)));
        assertThat(locationMap.get("C").getCoordinates().get(), is(new IntPair(10410,13777)));
        assertThat(locationMap.get("SHOVEL").getCoordinates().get(), is(new IntPair(10185,13797)));
    }
}
