package no.kreso;

import no.kreso.interval.IntervalOperation;
import no.kreso.interval.NullSafeIntervalType;

public class Main {
    public static void main(String[] args) {

        IntervalOperation<String> operation = new IntervalOperation<String>() {
            @Override
            public String apply(NullSafeIntervalType.LeftBound fst, NullSafeIntervalType.LeftBound snd) {
                return "Left and left";
            }

            @Override
            public String apply(NullSafeIntervalType.RightBound fst, NullSafeIntervalType.RightBound snd) {
                return "right and right";
            }

            @Override
            public String apply(NullSafeIntervalType.Unbound fst, NullSafeIntervalType.Unbound snd) {
                return "unbound and unbound";
            }
        };

        foo(operation);
    }

    public static void foo(IntervalOperation<String> operation) {
        NullSafeIntervalType.LeftBound leftBound = new NullSafeIntervalType.LeftBound(1, 3);
        NullSafeIntervalType.RightBound rightBound = new NullSafeIntervalType.RightBound(4, 5);
        String apply = operation.apply(leftBound, leftBound);
        System.out.println(apply);
        String accept = leftBound.accept(operation, leftBound);
        System.out.printf(accept);
    }
}
