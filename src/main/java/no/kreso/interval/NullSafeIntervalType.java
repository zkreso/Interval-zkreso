package no.kreso.interval;

import static no.kreso.interval.NullSafeIntervalType.LeftBound;
import static no.kreso.interval.NullSafeIntervalType.RightBound;
import static no.kreso.interval.NullSafeIntervalType.Unbound;

public sealed interface NullSafeIntervalType<SELF extends NullSafeIntervalType<SELF>> permits LeftBound, RightBound, Unbound {

    Integer start();
    Integer end();

    default <T> T accept(IntervalOperation<T> operation, SELF other) {
        return operation.apply((SELF) this, other);
    }

    record LeftBound(Integer start, Integer end) implements NullSafeIntervalType<LeftBound>{ }
    record RightBound(Integer start, Integer end) implements NullSafeIntervalType<RightBound>{ }
    record Unbound(Integer start, Integer end) implements NullSafeIntervalType<Unbound>{ }
}
