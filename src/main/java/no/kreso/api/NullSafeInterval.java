package no.kreso.api;

import no.kreso.core.NullSafeIntervalUtil;

import java.util.Optional;

public interface NullSafeInterval<T> extends Interval<T> {

    NullSafeComparator<T> comparator();

    default boolean isEmpty() {
        return NullSafeIntervalUtil.isEmpty(this, comparator());
    }

    default boolean subsetOf(Interval<T> other) {
        return NullSafeIntervalUtil.subsetOf(this, other, comparator());
    }

    default NullSafeInterval<T> intersection(Interval<T> other) {
        Interval<T> intersection = NullSafeIntervalUtil.intersection(this, other, comparator());
        return new ComparatorIntervalDefault<>(intersection.start(), intersection.end(), comparator());
    }

    default Optional<NullSafeInterval<T>> union(Interval<T> other) {
        return NullSafeIntervalUtil.union(this, other, comparator())
                .map((union) -> new ComparatorIntervalDefault<>(union.start(), union.end(), comparator()));
    }

    record ComparatorIntervalDefault<T, U extends NullSafeComparator<T>>(T start, T end, U comparator) implements NullSafeInterval<T> { }
}
