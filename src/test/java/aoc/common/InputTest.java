package aoc.common;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InputTest {

    @Test
    void lines_blocks_and_numbers() {
        Input input = Input.of("""
                a 1 -2
                b 30

                c 4
                """);

        assertEquals(List.of("a 1 -2", "b 30", "", "c 4"), input.lines());
        assertEquals(2, input.blocks().size());
        assertEquals(List.of(1L, -2L, 30L, 4L), input.longs());
        assertEquals(List.of(List.of(4L)), input.blocks().get(1).longsPerLine());
    }

    @Test
    void empty_input() {
        Input input = Input.of("");
        assertTrue(input.isEmpty());
        assertTrue(input.lines().isEmpty());
        assertTrue(input.blocks().isEmpty());
    }

    @Test
    void grid() {
        Grid grid = Input.of("#.\n.S").grid();
        assertEquals(2, grid.width());
        assertEquals(new Point(1, 1), grid.find('S').orElseThrow());
        assertEquals('#', grid.getOrDefault(new Point(5, 5), '#'));
        assertEquals(3, new Point(1, 1).neighbors8().stream().filter(grid::inBounds).count());
    }

    @Test
    void directions() {
        assertEquals(Direction.RIGHT, Direction.UP.turnRight());
        assertEquals(Direction.LEFT, Direction.UP.turnLeft());
        assertEquals(Direction.DOWN, Direction.UP.opposite());
        assertEquals(new Point(0, -1), Point.ORIGIN.move(Direction.parse('^')));
    }
}
