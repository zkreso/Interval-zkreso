package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;

public final class NullAsMaximum<T> implements NullSafeComparator<T> {

    private final Comparator<T> comparator;
    private final NullInterpretation nullInterpretation = NullInterpretation.POSITIVE_INFINITY;

    public NullAsMaximum(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    @Override
    public int compareStart(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, nullInterpretation);
    }

    @Override
    public int compareEnd(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, nullInterpretation);
    }

    @Override
    public int compareStartToEnd(T start, T end) {
        return NullSafeComparatorUtil.compareLike(start, end, comparator, nullInterpretation);
    }
}
