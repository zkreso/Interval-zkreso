package no.kreso.api;

/**
 * Interface whose only purpose is to be able to store two values at once.
 */
public interface Interval<T> {
    T start();
    T end();

    static <U> Interval<U> of(U start, U end) {
        return new IntervalDefault<>(start, end);
    }
}

record IntervalDefault<U>(U start, U end) implements Interval<U> {
}
