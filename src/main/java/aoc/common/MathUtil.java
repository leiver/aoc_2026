package aoc.common;

import java.util.Collection;

public final class MathUtil {

    private MathUtil() {
    }

    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public static long lcm(long a, long b) {
        return a == 0 || b == 0 ? 0 : Math.abs(a / gcd(a, b) * b);
    }

    public static long lcm(Collection<Long> values) {
        return values.stream().reduce(1L, MathUtil::lcm);
    }

    /** Modulo som alltid er ikke-negativ (for positiv m). */
    public static long mod(long a, long m) {
        return Math.floorMod(a, m);
    }
}
