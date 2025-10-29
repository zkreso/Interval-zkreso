package no.kreso.core;

import java.util.Comparator;

public abstract class NullSafeComparatorDefault<T> {

    private final NullInterpretation lower;
    private final NullInterpretation upper;
    private final Comparator<T> comparator;

    public NullSafeComparatorDefault(NullInterpretation lower, NullInterpretation upper, Comparator<T> comparator) {
        this.lower = lower;
        this.upper = upper;
        this.comparator = comparator;
    }

    public final int compareStart(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, lower);
    }

    public final int compareEnd(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, upper);
    }

    public final int compareStartToEnd(T start, T end) {
        return NullSafeComparatorUtil.compareStartToEnd(start, end, comparator, lower, upper);
    }
}
