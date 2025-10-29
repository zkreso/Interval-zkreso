package no.kreso.implementations;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorDefault;
import no.kreso.core.NullSafeIntervalUtil;

import java.util.Comparator;
import java.util.Optional;

public class Unbound<U> implements NullSafeInterval<U, Unbound.NullAsInfinity<U>> {

    private final U start;
    private final U end;
    private final NullAsInfinity<U> comparator;

    private static final NullAsInfinity<Comparable<Object>> NATURAL_ORDER = new NullAsInfinity<>(
            Comparator.<Comparable<Object>>naturalOrder(),
            NullInterpretation.NEGATIVE_INFINITY,
            NullInterpretation.POSITIVE_INFINITY
    );

    public Unbound(U start, U end, NullAsInfinity<U> comparator) {
        boolean isEmpty = comparator.compareStartToEnd(start, end) >= 0;
        this.start = start;
        this.end = isEmpty ? start : end;
        this.comparator = comparator;
    }

    public static <U extends Comparable<? super U>> Unbound<U> of(U start, U end) {
        //noinspection unchecked
        return new Unbound<>(start, end, (NullAsInfinity<U>) NATURAL_ORDER);
    }

    @Override
    public boolean isEmpty() {
        return NullSafeIntervalUtil.isEmpty(this, comparator);
    }

    @Override
    public boolean subsetOf(NullSafeInterval<U, NullAsInfinity<U>> other) {
        return NullSafeIntervalUtil.subsetOf(this, other, comparator);
    }

    @Override
    public NullSafeInterval<U, NullAsInfinity<U>> intersection(NullSafeInterval<U, NullAsInfinity<U>> other) {
        Interval<U> intersection = NullSafeIntervalUtil.intersection(this, other, comparator);
        return new Unbound<>(intersection.start(), intersection.end(), comparator);
    }

    @Override
    public Optional<NullSafeInterval<U, NullAsInfinity<U>>> union(NullSafeInterval<U, NullAsInfinity<U>> other) {
        Optional<Interval<U>> union = NullSafeIntervalUtil.union(this, other, comparator);
        return union.map(interval -> new Unbound<>(interval.start(), interval.end(), comparator));
    }

    @Override
    public U start() {
        return start;
    }

    @Override
    public U end() {
        return end;
    }

    public static final class NullAsInfinity<T> extends NullSafeComparatorDefault<T> implements NullSafeComparator<T> {
        public NullAsInfinity(
                Comparator<T> comparator,
                NullInterpretation lower,
                NullInterpretation upper
        ) {
            super(lower, upper, comparator);
        }
    }
}
