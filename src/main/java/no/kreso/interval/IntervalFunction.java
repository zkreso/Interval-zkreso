package no.kreso.interval;

public interface IntervalFunction<T> {

    default <U, S extends NullSafeInterval<U, S>> T apply(S interval) {
        return interval.accept(this);
    }

    <U> T apply(NullSafeInterval.LeftBound<U> interval);
    <U> T apply(NullSafeInterval.RightBound<U> interval);
    <U> T apply(NullSafeInterval.Unbound<U> interval);

}
