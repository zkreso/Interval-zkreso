package no.kreso.implementations;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullSafeIntervalUtil;

import java.util.Comparator;
import java.util.Optional;

/**
 * Interval for which null represents negative infinity
 */
public final class LeftOpen<U> implements NullSafeInterval<U, NullAsMinimum<U>> {

    private final U start;
    private final U end;
    private final NullSafeComparator<U> comparator;

    private LeftOpen(U start, U end, NullSafeComparator<U> comparator) {
        this.start = start;
        this.end = end;
        this.comparator = comparator;
    }

    public static <U extends Comparable<? super U>> LeftOpen<U> of(U start, U end) {
        NullAsMinimum<U> comparator = new NullAsMinimum<>(Comparator.<U>naturalOrder());
        boolean isEmpty = comparator.compareStartToEnd(start, end) >= 0;
        return new LeftOpen<>(start, isEmpty ? start : end, comparator);
    }

    @Override
    public boolean isEmpty() {
        return NullSafeIntervalUtil.isEmpty(this, comparator);
    }

    @Override
    public boolean subsetOf(NullSafeInterval<U, NullAsMinimum<U>> other) {
        return NullSafeIntervalUtil.subsetOf(this, other, comparator);
    }

    @Override
    public NullSafeInterval<U, NullAsMinimum<U>> intersection(NullSafeInterval<U, NullAsMinimum<U>> other) {
        Interval<U> intersection = NullSafeIntervalUtil.intersection(this, other, comparator);
        return new LeftOpen<>(intersection.start(), intersection.end(), comparator);
    }

    @Override
    public Optional<NullSafeInterval<U, NullAsMinimum<U>>> union(NullSafeInterval<U, NullAsMinimum<U>> other) {
        Optional<Interval<U>> union = NullSafeIntervalUtil.union(this, other, comparator);
        return union.map(interval -> new LeftOpen<>(interval.start(), interval.end(), comparator));
    }

    @Override
    public U start() {
        return start;
    }

    @Override
    public U end() {
        return end;
    }
}
