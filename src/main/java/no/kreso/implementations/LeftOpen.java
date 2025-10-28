package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;

/** Interval for which null represents negative infinity */
public record LeftOpen<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, NullAsMinimum<U>> {

    public static <U extends Comparable<? super U>> LeftOpen<U> of(U start, U end) {
        return new LeftOpen<>(start, end, new NullAsMinimum<>(Comparator.<U>naturalOrder()));
    }

    @Override
    public boolean isEmpty() {
        return NullSafeComparatorUtil.isEmpty(this, comparator);
    }

    @Override
    public boolean subsetOf(NullSafeInterval<U, NullAsMinimum<U>> other) {
        return NullSafeComparatorUtil.subsetOf(this, other, comparator);
    }
}
