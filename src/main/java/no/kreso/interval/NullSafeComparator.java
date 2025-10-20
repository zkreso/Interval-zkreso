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

    record Unbound<T>(Comparator<T> comparator) implements NullSafeComparator<T> {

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
}
