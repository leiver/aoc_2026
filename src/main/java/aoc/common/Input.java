package aoc.common;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Puzzle-input med vanlige parse-hjelpere. */
public final class Input {

    private static final Pattern NUMBER = Pattern.compile("-?\\d+");

    private final String text;

    private Input(String text) {
        this.text = text.replace("\r\n", "\n").stripTrailing();
    }

    public static Input of(String text) {
        return new Input(text);
    }

    public static Input fromFile(Path path) {
        try {
            return new Input(Files.readString(path));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    /** Hele teksten, uten avsluttende linjeskift. */
    public String text() {
        return text;
    }

    public boolean isEmpty() {
        return text.isEmpty();
    }

    public List<String> lines() {
        return text.isEmpty() ? List.of() : text.lines().toList();
    }

    /** Blokker skilt av blanke linjer, hver som egen Input. */
    public List<Input> blocks() {
        if (text.isEmpty()) {
            return List.of();
        }
        return Arrays.stream(text.split("\n\\s*\n")).map(Input::of).toList();
    }

    /** Alle heltall i teksten (inkl. negative), i rekkefølge. */
    public List<Long> longs() {
        return longs(text);
    }

    /** Alle heltall per linje. */
    public List<List<Long>> longsPerLine() {
        return lines().stream().map(Input::longs).toList();
    }

    public Grid grid() {
        return Grid.of(lines());
    }

    public static List<Long> longs(String s) {
        List<Long> result = new ArrayList<>();
        Matcher m = NUMBER.matcher(s);
        while (m.find()) {
            result.add(Long.parseLong(m.group()));
        }
        return result;
    }

    @Override
    public String toString() {
        return text;
    }
}
