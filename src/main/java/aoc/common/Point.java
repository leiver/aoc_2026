package aoc.common;

import java.util.List;

/** 2D-punkt. x = kolonne, y = rad (y øker nedover, som i input). */
public record Point(int x, int y) {

    public static final Point ORIGIN = new Point(0, 0);

    public Point plus(Point other) {
        return new Point(x + other.x, y + other.y);
    }

    public Point minus(Point other) {
        return new Point(x - other.x, y - other.y);
    }

    public Point times(int k) {
        return new Point(x * k, y * k);
    }

    public Point move(Direction dir) {
        return move(dir, 1);
    }

    public Point move(Direction dir, int steps) {
        return new Point(x + dir.dx * steps, y + dir.dy * steps);
    }

    public int manhattan(Point other) {
        return Math.abs(x - other.x) + Math.abs(y - other.y);
    }

    /** Opp, høyre, ned, venstre. */
    public List<Point> neighbors4() {
        return Direction.ORTHOGONAL.stream().map(this::move).toList();
    }

    /** Inkludert diagonaler. */
    public List<Point> neighbors8() {
        return Direction.ALL.stream().map(this::move).toList();
    }
}
