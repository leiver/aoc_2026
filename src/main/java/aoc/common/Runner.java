package aoc.common;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.IntStream;

/** Finner dager via refleksjon, leser input, kjører delene og printer resultat med tidsbruk. */
public final class Runner {

    public static final int DAYS = 12;
    public static final Path INPUT_DIR = Path.of("inputs");

    private Runner() {
    }

    public static List<Integer> allDays() {
        return IntStream.rangeClosed(1, DAYS).boxed().toList();
    }

    public static void run(List<Integer> days) {
        days.forEach(Runner::run);
    }

    public static void run(int dayNumber) {
        System.out.printf("=== Dag %02d ===%n", dayNumber);
        Day day = load(dayNumber);
        if (day == null) {
            System.out.printf("Fant ikke klassen %s%n%n", className(dayNumber));
            return;
        }
        Input input = loadInput(dayNumber);
        runPart("Del 1", day::part1, input);
        runPart("Del 2", day::part2, input);
        System.out.println();
    }

    public static Path inputPath(int dayNumber) {
        return INPUT_DIR.resolve("day%02d.txt".formatted(dayNumber));
    }

    static String className(int dayNumber) {
        return "aoc.days.Day%02d".formatted(dayNumber);
    }

    static Day load(int dayNumber) {
        try {
            return (Day) Class.forName(className(dayNumber)).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException e) {
            return null;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Kunne ikke instansiere " + className(dayNumber), e);
        }
    }

    private static Input loadInput(int dayNumber) {
        Path path = inputPath(dayNumber);
        if (!Files.exists(path)) {
            System.out.printf("Advarsel: fant ikke %s – kjører med tom input%n", path);
            return Input.of("");
        }
        return Input.fromFile(path);
    }

    private static void runPart(String name, Function<Input, Object> part, Input input) {
        long start = System.nanoTime();
        try {
            Object result = part.apply(input);
            double ms = (System.nanoTime() - start) / 1_000_000.0;
            String shown = result == null ? "(ingen resultat)" : result.toString();
            System.out.printf(Locale.ROOT, "%s: %-20s [%.1f ms]%n", name, shown, ms);
        } catch (RuntimeException e) {
            System.out.printf("%s: FEIL – %s%n", name, e);
            e.printStackTrace(System.out);
        }
    }
}
