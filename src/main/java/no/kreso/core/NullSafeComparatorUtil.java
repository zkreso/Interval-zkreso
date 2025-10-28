package no.kreso.core;

import java.util.Comparator;

public enum NullSafeComparatorUtil {

    ; // no members necessary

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
        // We can do this because we already determined above that lower and upper are opposite of each-other, so that:
        // - If start is null, then it's lower than anything other than anything end can be.
        // - If end is null, then it's higher than anything start can be.
        if (start == null || end == null) {
            return lower.signum();
        }
        return comparator.compare(start, end);
    }
}
