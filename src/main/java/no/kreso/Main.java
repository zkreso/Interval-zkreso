package no.kreso;

import no.kreso.interval.IntervalBiFunction;
import no.kreso.interval.NullSafeInterval;

public class Main {
    public static void main(String[] args) {

        IntervalBiFunction operation = new IntervalBiFunction<>() {
            @Override
            public String apply(NullSafeInterval.LeftBound fst, NullSafeInterval.LeftBound snd) {
                return "Left and left";
            }

            @Override
            public String apply(NullSafeInterval.RightBound fst, NullSafeInterval.RightBound snd) {
                return "right and right";
            }

            @Override
            public String apply(NullSafeInterval.Unbound fst, NullSafeInterval.Unbound snd) {
                return "unbound and unbound";
            }
        };

        foo(operation);
    }

    public static void foo(IntervalBiFunction<String> operation) {
        NullSafeInterval.LeftBound<Integer> leftBound = new NullSafeInterval.LeftBound<>(1, 3);
        NullSafeInterval.RightBound<Integer> rightBound = new NullSafeInterval.RightBound<>(4, 5);
        NullSafeInterval.LeftBound<String> stringLeftBound = new NullSafeInterval.LeftBound<>("Hello", "World");
        String apply = operation.apply(leftBound, leftBound);
        System.out.println(apply);
        String accept = leftBound.accept(operation, leftBound);
        System.out.printf(accept);
    }
}
