package no.kreso.implementations;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullSafeIntervalUtil;

import java.util.Comparator;
import java.util.Optional;

/**
 * Interval for which null represents positive infinity
 */
public final class RightOpen<U> implements NullSafeInterval<U, NullAsMaximum<U>> {

    private final U start;
    private final U end;
    private final NullSafeComparator<U> comparator;

    private RightOpen(U start, U end, NullSafeComparator<U> comparator) {
        this.start = start;
        this.end = end;
        this.comparator = comparator;
    }

    public static <U extends Comparable<? super U>> RightOpen<U> of(U start, U end) {
        NullAsMaximum<U> comparator = new NullAsMaximum<>(Comparator.<U>naturalOrder());
        boolean isEmpty = comparator.compareStartToEnd(start, end) >= 0;
        return new RightOpen<>(start, isEmpty ? start : end, comparator);
    }

    @Override
    public boolean isEmpty() {
        return NullSafeIntervalUtil.isEmpty(this, comparator);
    }

    @Override
    public boolean subsetOf(NullSafeInterval<U, NullAsMaximum<U>> other) {
        return NullSafeIntervalUtil.subsetOf(this, other, comparator);
    }

    @Override
    public NullSafeInterval<U, NullAsMaximum<U>> intersection(NullSafeInterval<U, NullAsMaximum<U>> other) {
        Interval<U> intersection = NullSafeIntervalUtil.intersection(this, other, comparator);
        return new RightOpen<>(intersection.start(), intersection.end(), comparator);
    }

    @Override
    public Optional<NullSafeInterval<U, NullAsMaximum<U>>> union(NullSafeInterval<U, NullAsMaximum<U>> other) {
        Optional<Interval<U>> union = NullSafeIntervalUtil.union(this, other, comparator);
        return union.map(interval -> new RightOpen<>(interval.start(), interval.end(), comparator));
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
