package no.kreso.interval;

import no.kreso.operations.NullInterpretation;

import java.util.Comparator;

public class NullSafeComparatorUtil {

    public static <T> boolean isEmpty(T fst, T snd, NullSafeComparator<T> comparator) {
        return comparator.compareStartToEnd(fst, snd) >= 0;
    }

    public static <T> boolean subsetOf(T leftStart, T leftEnd, T rightStart, T rightEnd, NullSafeComparator<T> comparator) {
        if (isEmpty(leftStart, leftEnd, comparator)) {
            return true;
        }
        if (isEmpty(rightStart, rightEnd, comparator)) {
            return false;
        }
        return comparator.compareStart(leftStart, rightStart) >= 0 && comparator.compareEnd(leftEnd, rightEnd) <= 0;
    }

    public static <T> int compareLike(T fst, T snd, Comparator<T> comparator, NullInterpretation nullInterpretation) {
        if (fst == null && snd == null) {
            return 0;
        } else if (fst == null) {
            return nullInterpretation.signum();
        } else if (snd == null) {
            return -nullInterpretation.signum();
        } else {
            return comparator.compare(fst, snd);
        }
    }

    public static <T> int compareStartToEnd(T start, T end, Comparator<T> comparator, NullInterpretation lower, NullInterpretation upper) {
        if (lower == upper) {
            return compareLike(start, end, comparator, lower);
        }
        if (start == null) {
            return lower.signum();
        }
        if (end == null) {
            return -upper.signum();
        }
        return comparator.compare(start, end);
    }
}
