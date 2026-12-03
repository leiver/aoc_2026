package aoc.days;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import aoc.common.Day;
import aoc.common.Input;

/** https://adventofcode.com/2026/day/1 */
public class Day01 implements Day {

    @Override
    public Object part1(Input input) {
        return input.longs()
                .stream()
                .collect(Collectors.groupingBy(Function.identity()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparing(entry -> entry.getValue().size(), Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    @Override
    public Object part2(Input input) {
        return input.longs()
                .stream()
                .collect(Collectors.groupingBy(Function.identity()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparing(entry -> entry.getValue().size()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }
}
