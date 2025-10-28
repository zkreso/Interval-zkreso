package no.kreso.api;

import no.kreso.core.NullSafeComparatorUtil;
import no.kreso.implementations.NullAsMaximum;
import no.kreso.implementations.NullAsMinimum;

import java.util.Comparator;

public interface NullSafeInterval<T, U extends NullSafeComparator<T>> {

    T start();
    T end();

    boolean isEmpty();
    boolean subsetOf(NullSafeInterval<T, U> other);

    static <U extends Comparable<? super U>> LeftBoundInterval<U> leftBound(U start, U end) {
        return new LeftBoundInterval<>(start, end, new NullAsMaximum<>(Comparator.<U>naturalOrder()));
    }

    static <U extends Comparable<? super U>> RightBoundInterval<U> rightBound(U start, U end) {
        return new RightBoundInterval<>(start, end, new NullAsMinimum<>(Comparator.<U>naturalOrder()));
    }

    record LeftBoundInterval<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, NullAsMaximum<U>> {
        @Override
        public boolean isEmpty() {
            return NullSafeComparatorUtil.isEmpty(start, end, comparator);
        }

        @Override
        public boolean subsetOf(NullSafeInterval<U, NullAsMaximum<U>> other) {
            return NullSafeComparatorUtil.subsetOf(this.start, this.end, other.start(), other.end(), comparator);
        }
    }

    record RightBoundInterval<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, NullAsMinimum<U>> {
        @Override
        public boolean isEmpty() {
            return NullSafeComparatorUtil.isEmpty(start, end, comparator);
        }

        @Override
        public boolean subsetOf(NullSafeInterval<U, NullAsMinimum<U>> other) {
            return NullSafeComparatorUtil.subsetOf(this.start, this.end, other.start(), other.end(), comparator);
        }
    }
}
