package no.kreso.interval;

import no.kreso.interval.NullSafeComparator.LeftBound;
import no.kreso.interval.NullSafeComparator.RightBound;

import java.util.Comparator;

public interface NullSafeInterval<T, U extends NullSafeComparator<T>> {

    T start();
    T end();

    boolean isEmpty();
    boolean subsetOf(NullSafeInterval<T, U> other);

    static <U extends Comparable<? super U>> LeftBoundInterval<U> leftBound(U start, U end) {
        return new LeftBoundInterval<>(start, end, NullSafeComparator.leftBound(Comparator.<U>naturalOrder()));
    }

    static <U extends Comparable<? super U>> RightBoundInterval<U> rightBound(U start, U end) {
        return new RightBoundInterval<>(start, end, NullSafeComparator.leftBound(Comparator.<U>naturalOrder()));
    }

    record LeftBoundInterval<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, LeftBound<U>> {
        @Override
        public boolean isEmpty() {
            return NullSafeComparatorUtil.isEmpty(start, end, comparator);
        }

        @Override
        public boolean subsetOf(NullSafeInterval<U, LeftBound<U>> other) {
            return NullSafeComparatorUtil.subsetOf(this.start, this.end, other.start(), other.end(), comparator);
        }
    }

    record RightBoundInterval<U>(U start, U end, NullSafeComparator<U> comparator) implements NullSafeInterval<U, RightBound<U>> {
        @Override
        public boolean isEmpty() {
            return NullSafeComparatorUtil.isEmpty(start, end, comparator);
        }

        @Override
        public boolean subsetOf(NullSafeInterval<U, RightBound<U>> other) {
            return NullSafeComparatorUtil.subsetOf(this.start, this.end, other.start(), other.end(), comparator);
        }
    }
}
