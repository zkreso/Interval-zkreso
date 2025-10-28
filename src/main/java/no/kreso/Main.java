package no.kreso;

import no.kreso.api.NullSafeInterval;
import no.kreso.api.NullSafeInterval.LeftBoundInterval;
import no.kreso.api.NullSafeInterval.RightBoundInterval;

public class Main {
    public static void main(String[] args) {
        LeftBoundInterval<String> leftBound = NullSafeInterval.leftBound("Hello", "World");
        RightBoundInterval<String> rightBound = NullSafeInterval.rightBound("Hello", "friend");
    }
}
