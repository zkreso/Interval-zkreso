package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.core.NullInterpretation;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;

public record NullAsInfinity<T>(
        Comparator<T> comparator,
        NullInterpretation lower,
        NullInterpretation upper
) implements NullSafeComparator<T> {

    public static <U extends Comparable<? super U>> NullAsInfinity<U> naturalOrder() {
        return new NullAsInfinity<>(Comparator.<U>naturalOrder(), NullInterpretation.NEGATIVE_INFINITY, NullInterpretation.POSITIVE_INFINITY);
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
