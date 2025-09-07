package no.kreso.interval;

public interface IntervalConsumer {

    default <U, S extends NullSafeInterval<U, S>> void apply(S interval) {
        interval.accept(this);
    }

    <U> void apply(NullSafeInterval.LeftBound<U> interval);
    <U> void apply(NullSafeInterval.RightBound<U> interval);
    <U> void apply(NullSafeInterval.Unbound<U> interval);
}
