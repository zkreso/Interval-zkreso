package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;

public final class NullAsInfinity<T> implements NullSafeComparator<T> {

    private final Comparator<T> comparator;
    private final NullInterpretation lower = NullInterpretation.NEGATIVE_INFINITY;
    private final NullInterpretation upper = NullInterpretation.POSITIVE_INFINITY;

    public NullAsInfinity(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    @Override
    public int compareStart(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, lower);
    }

    @Override
    public int compareEnd(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, upper);
    }

    @Override
    public int compareStartToEnd(T start, T end) {
        return NullSafeComparatorUtil.compareStartToEnd(start, end, comparator, lower, upper);
    }
}
