package aoc.days;

import static no.spk.panda.functional.Gatherers.slidingWindow;
import static no.spk.panda.functional.Tuple.tuple;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import no.spk.panda.functional.Tuple;
import no.spk.panda.functional.Tuple2;
import no.spk.panda.functional.Tuple3;

import aoc.common.Day;
import aoc.common.Input;

/** https://adventofcode.com/2026/day/2 */
public class Day02 implements Day {

    private static List<String> waypoints = List.of("r", "o", "y", "g", "b", "v");

    @Override
    public Object part1(Input input) {
        return Stream.concat(Stream.of("r"),Arrays.stream(input.text().split("")))
                .gather(slidingWindow())
                .map(nesteSteg -> tuple(waypoints.indexOf(nesteSteg._1), waypoints.indexOf(nesteSteg._2)))
                .map(this::kalkulerSteg)
                .map(x -> x._3)
                .reduce(0L, Long::sum);
    }

    private Tuple3<Integer, Integer, Long> kalkulerSteg(final Tuple2<Integer, Integer> nesteSteg) {
        if (nesteSteg._1 < nesteSteg._2) {
            return tuple(nesteSteg._1, nesteSteg._2, (long) (nesteSteg._2 - nesteSteg._1));
        } else {
            return tuple(nesteSteg._1, nesteSteg._2, 6L - nesteSteg._1 + nesteSteg._2);
        }
    }

    @Override
    public Object part2(Input input) {
        return ((input.text().length() - 5) * 6) + 25;
//        return Stream.concat(Stream.of("r"),Arrays.stream(input.text().split("")))
//                .collect(Collectors.groupingBy(Function.identity()))
//                .entrySet()
//                .stream()
//                .map(entry -> tuple(entry.getKey(), entry.getValue().size()))
//                .reduce(0L, steg -> steg._2())
//                ;
    }
}
