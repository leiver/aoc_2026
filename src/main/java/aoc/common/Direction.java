package aoc.common;

import java.util.List;

/** Retninger i grid der y øker nedover. */
public enum Direction {
    UP(0, -1),
    UP_RIGHT(1, -1),
    RIGHT(1, 0),
    DOWN_RIGHT(1, 1),
    DOWN(0, 1),
    DOWN_LEFT(-1, 1),
    LEFT(-1, 0),
    UP_LEFT(-1, -1);

    public static final List<Direction> ORTHOGONAL = List.of(UP, RIGHT, DOWN, LEFT);
    public static final List<Direction> ALL = List.of(values());

    public final int dx;
    public final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /** 90° med klokka. */
    public Direction turnRight() {
        return rotate(2);
    }

    /** 90° mot klokka. */
    public Direction turnLeft() {
        return rotate(-2);
    }

    public Direction opposite() {
        return rotate(4);
    }

    /** Roter i steg på 45° med klokka (negativ = mot klokka). */
    public Direction rotate(int steps) {
        Direction[] all = values();
        return all[Math.floorMod(ordinal() + steps, all.length)];
    }

    /** Tolker ^ > v < og U R D L / N E S W. */
    public static Direction parse(char c) {
        return switch (c) {
            case '^', 'U', 'N' -> UP;
            case '>', 'R', 'E' -> RIGHT;
            case 'v', 'D', 'S' -> DOWN;
            case '<', 'L', 'W' -> LEFT;
            default -> throw new IllegalArgumentException("Ukjent retning: " + c);
        };
    }
}
