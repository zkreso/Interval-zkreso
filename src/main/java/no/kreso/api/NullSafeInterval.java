package no.kreso.api;

public interface NullSafeInterval<T, U extends NullSafeComparator<T>> extends Interval<T> {
    boolean isEmpty();
    boolean subsetOf(NullSafeInterval<T, U> other);
}
