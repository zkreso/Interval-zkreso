package no.kreso.api;

import java.util.Optional;

public interface NullSafeInterval<T, U extends NullSafeComparator<T>> extends Interval<T> {
    boolean isEmpty();
    boolean subsetOf(NullSafeInterval<T, U> other);
    NullSafeInterval<T, U> intersection(NullSafeInterval<T, U> other);
    Optional<NullSafeInterval<T, U>> union(NullSafeInterval<T, U> other);
}
