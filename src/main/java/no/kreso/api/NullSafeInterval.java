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
        return new NullSafeIntervalDefault<>(intersection.start(), intersection.end(), comparator());
    }

    default Optional<NullSafeInterval<T>> union(Interval<T> other) {
        return NullSafeIntervalUtil.union(this, other, comparator())
                .map((union) -> new NullSafeIntervalDefault<>(union.start(), union.end(), comparator()));
    }

    record NullSafeIntervalDefault<T>(T start, T end, NullSafeComparator<T> comparator) implements NullSafeInterval<T> { }
}
