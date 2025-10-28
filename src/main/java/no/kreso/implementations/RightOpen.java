package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.core.NullSafeComparatorUtil;

import java.util.Comparator;

/** Interval for which null represents positive infinity */
public record RightOpen<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, NullAsMaximum<U>> {

    public static <U extends Comparable<? super U>> RightOpen<U> of(U start, U end) {
        return new RightOpen<>(start, end, new NullAsMaximum<>(Comparator.<U>naturalOrder()));
    }

    @Override
    public boolean isEmpty() {
        return NullSafeComparatorUtil.isEmpty(this, comparator);
    }

    @Override
    public boolean subsetOf(NullSafeInterval<U, NullAsMaximum<U>> other) {
        return NullSafeComparatorUtil.subsetOf(this, other, comparator);
    }
}
