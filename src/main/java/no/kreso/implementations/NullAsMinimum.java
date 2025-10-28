package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;
import java.util.Objects;

public final class NullAsMinimum<T> implements NullSafeComparator<T> {

    private final Comparator<T> comparator;

    public NullAsMinimum(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    public static <U extends Comparable<? super U>> NullAsMinimum<U> naturalOrder() {
        return new NullAsMinimum<>(Comparator.<U>naturalOrder());
    }

    private int compareLike(T fst, T snd) {
        return NullSafeComparatorUtil.compareLike(fst, snd, comparator, NullInterpretation.NEGATIVE_INFINITY);
    }

    @Override
    public int compareStart(T fst, T snd) {
        return compareLike(fst, snd);
    }

    @Override
    public int compareEnd(T fst, T snd) {
        return compareLike(fst, snd);
    }

    @Override
    public int compareStartToEnd(T start, T end) {
        return compareLike(start, end);
    }
}
