package no.kreso.interval;

import no.kreso.operations.NullInterpretation;

import java.util.Comparator;

public interface NullSafeComparator<T> {

    int compareStart(T fst, T snd);
    int compareEnd(T fst, T snd);
    int compareStartToEnd(T start, T end);

    static <U> LeftBound<U> leftBound(Comparator<U> comparator) {
        return new LeftBound<>(comparator);
    }

    static <U> RightBound<U> rightBound(Comparator<U> comparator) {
        return new RightBound<>(comparator);
    }

    static <U> Unbound<U> unbound(Comparator<U> comparator) {
        return new Unbound<>(comparator, NullInterpretation.NEGATIVE_INFINITY, NullInterpretation.POSITIVE_INFINITY);
    }

    static <U> NullSafeComparator<U> custom(Comparator<U> comparator, NullInterpretation lower, NullInterpretation upper) {
        return new Unbound<>(comparator, lower, upper);
    }

    record LeftBound<T>(Comparator<T> comparator) implements NullSafeComparator<T> {

        private int compareLike(T fst, T snd) {
            return NullSafeComparatorUtil.compareLike(fst, snd, comparator, NullInterpretation.POSITIVE_INFINITY);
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

    record RightBound<T>(Comparator<T> comparator) implements NullSafeComparator<T> {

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

    record Unbound<T>(Comparator<T> comparator, NullInterpretation lower, NullInterpretation upper) implements NullSafeComparator<T> {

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
}
