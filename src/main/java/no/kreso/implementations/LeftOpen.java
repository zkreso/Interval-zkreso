package no.kreso.implementations;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorDefault;
import no.kreso.core.NullSafeIntervalUtil;

import java.util.Comparator;
import java.util.Date;
import java.util.Optional;

/**
 * Interval for which null represents negative infinity
 */
public final class LeftOpen<U> implements NullSafeInterval<U, LeftOpen.NullAsMinimum<U>> {

    private final U start;
    private final U end;
    private final NullSafeComparator<U> comparator;

    private static final NullAsMinimum<Comparable<Object>> NATURAL_ORDER = new NullAsMinimum<>(Comparator.<Comparable<Object>>naturalOrder());

    private LeftOpen(U start, U end, NullSafeComparator<U> comparator) {
        boolean isEmpty = comparator.compareStartToEnd(start, end) >= 0;
        this.start = start;
        this.end = isEmpty ? start : end;
        this.comparator = comparator;
    }

    public LeftOpen(U start, U end, Comparator<U> comparator) {
        this(start, end, new NullAsMinimum<>(comparator));
    }


    public static <U extends Comparable<? super U>> LeftOpen<U> of(U start, U end) {
        //noinspection unchecked
        return new LeftOpen<>(start, end, (NullAsMinimum<U>) NATURAL_ORDER);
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

    public static final class NullAsMinimum<T> extends NullSafeComparatorDefault<T> implements NullSafeComparator<T> {
        private NullAsMinimum(Comparator<T> comparator) {
            super(NullInterpretation.NEGATIVE_INFINITY, NullInterpretation.NEGATIVE_INFINITY, comparator);
        }
    }
}
