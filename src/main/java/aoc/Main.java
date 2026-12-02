package aoc;

import aoc.common.Runner;

import java.util.ArrayList;
import java.util.List;

/**
 * Inngang. Argumenter:
 * <ul>
 *   <li>ingen       – kjør alle dager</li>
 *   <li>{@code 3}   – kjør dag 3</li>
 *   <li>{@code 1 4} – kjør dag 1 og 4</li>
 *   <li>{@code 2-5} – kjør dag 2 til 5</li>
 * </ul>
 */
public class Main {

    public static void main(String[] args) {
        Runner.run(parseDays(args));
    }

    private static List<Integer> parseDays(String[] args) {
        if (args.length == 0) {
            return Runner.allDays();
        }
        List<Integer> days = new ArrayList<>();
        for (String arg : args) {
            if (arg.contains("-")) {
                String[] range = arg.split("-");
                int from = Integer.parseInt(range[0].trim());
                int to = Integer.parseInt(range[1].trim());
                for (int d = from; d <= to; d++) {
                    days.add(d);
                }
            } else {
                days.add(Integer.parseInt(arg.trim()));
            }
        }
        return days;
    }
}
