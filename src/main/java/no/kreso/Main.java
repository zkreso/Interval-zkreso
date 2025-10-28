package no.kreso;

import no.kreso.interval.NullSafeInterval;
import no.kreso.interval.NullSafeInterval.LeftBoundInterval;
import no.kreso.interval.NullSafeInterval.RightBoundInterval;

public class Main {
    public static void main(String[] args) {
        LeftBoundInterval<String> leftBound = NullSafeInterval.leftBound("Hello", "World");
        RightBoundInterval<String> rightBound = NullSafeInterval.rightBound("Hello", "friend");
    }
}
