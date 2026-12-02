package aoc.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/** Muterbart tegn-grid. Indekseres med {@link Point} (x = kolonne, y = rad). */
public final class Grid {

    private final char[][] cells;
    private final int width;
    private final int height;

    private Grid(char[][] cells) {
        this.cells = cells;
        this.height = cells.length;
        this.width = height == 0 ? 0 : cells[0].length;
    }

    public static Grid of(List<String> lines) {
        return new Grid(lines.stream().map(String::toCharArray).toArray(char[][]::new));
    }

    public static Grid filled(int width, int height, char c) {
        char[][] cells = new char[height][width];
        for (char[] row : cells) {
            Arrays.fill(row, c);
        }
        return new Grid(cells);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public boolean inBounds(Point p) {
        return p.y() >= 0 && p.y() < height && p.x() >= 0 && p.x() < cells[p.y()].length;
    }

    public char get(Point p) {
        return cells[p.y()][p.x()];
    }

    /** Tegnet i p, eller {@code fallback} utenfor grid. */
    public char getOrDefault(Point p, char fallback) {
        return inBounds(p) ? get(p) : fallback;
    }

    public void set(Point p, char c) {
        cells[p.y()][p.x()] = c;
    }

    /** Alle punkter, rad for rad. */
    public List<Point> points() {
        List<Point> result = new ArrayList<>(width * height);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < cells[y].length; x++) {
                result.add(new Point(x, y));
            }
        }
        return result;
    }

    public List<Point> findAll(char c) {
        return points().stream().filter(p -> get(p) == c).toList();
    }

    public Optional<Point> find(char c) {
        return points().stream().filter(p -> get(p) == c).findFirst();
    }

    public Grid copy() {
        char[][] copy = new char[height][];
        for (int y = 0; y < height; y++) {
            copy[y] = cells[y].clone();
        }
        return new Grid(copy);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (char[] row : cells) {
            sb.append(row).append('\n');
        }
        return sb.toString();
    }
}
