package no.kreso.implementations;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorDefault;
import no.kreso.core.NullSafeIntervalUtil;

import java.util.Comparator;
import java.util.Optional;

/**
 * Interval for which null represents positive infinity
 */
public final class RightOpen<U> implements NullSafeInterval<U, RightOpen.NullAsMaximum<U>> {

    private final U start;
    private final U end;
    private final NullAsMaximum<U> comparator;

    private static final NullAsMaximum<Comparable<Object>> NATURAL_ORDER = new NullAsMaximum<>(Comparator.<Comparable<Object>>naturalOrder());

    public RightOpen(U start, U end, NullAsMaximum<U> comparator) {
        boolean isEmpty = comparator.compareStartToEnd(start, end) >= 0;
        this.start = start;
        this.end = isEmpty ? start : end;
        this.comparator = comparator;
    }

    public static <U extends Comparable<? super U>> RightOpen<U> of(U start, U end) {
        //noinspection unchecked
        return new RightOpen<>(start, end, (NullAsMaximum<U>) NATURAL_ORDER);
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

    public static final class NullAsMaximum<T> extends NullSafeComparatorDefault<T> implements NullSafeComparator<T> {
        public NullAsMaximum(Comparator<T> comparator) {
            super(NullInterpretation.POSITIVE_INFINITY, NullInterpretation.POSITIVE_INFINITY, comparator);
        }
    }
}
