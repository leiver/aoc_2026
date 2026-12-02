package aoc.common;

/**
 * En dag i kalenderen. Implementeres som {@code aoc.days.DayNN} – Runner finner klassen automatisk.
 * Returner {@code null} så lenge delen ikke er løst.
 */
public interface Day {

    Object part1(Input input);

    Object part2(Input input);
}
