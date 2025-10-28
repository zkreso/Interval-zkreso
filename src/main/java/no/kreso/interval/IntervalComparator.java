package no.kreso.interval;

import no.kreso.operations.NullInterpretation;

import java.util.Comparator;

import static no.kreso.operations.NullInterpretation.*;

public class IntervalComparator<T> {

    private final Comparator<T> comparator;
    private final NullInterpretation lower;
    private final NullInterpretation upper;

    private IntervalComparator(Comparator<T> comparator, NullInterpretation lower, NullInterpretation upper) {
        this.comparator = comparator;
        this.lower = lower;
        this.upper = upper;
    }

    public static <U> IntervalComparator<U> leftBound(Comparator<U> comparator) {
        return new IntervalComparator<>(Comparator.nullsLast(comparator), POSITIVE_INFINITY, POSITIVE_INFINITY);
    }

    public static <U> IntervalComparator<U> rightBound(Comparator<U> comparator) {
        return new IntervalComparator<>(Comparator.nullsFirst(comparator), NEGATIVE_INFINITY, NEGATIVE_INFINITY);
    }

    public static <U> IntervalComparator<U> custom(Comparator<U> comparator, NullInterpretation lower, NullInterpretation upper) {
        return new IntervalComparator<>(comparator, lower, upper);
    }

    public int compareStart(T fst, T snd) {
        return comparator.compare(fst, snd);
    }

    public int compareEnd(T fst, T snd) {
        return comparator.compare(fst, snd);
    }

    public int compareStartToEnd(T start, T end) {
        if (lower == upper) {
            return comparator.compare(start, end);
        }
        if (start == null) {
            return lower.signum();
        }
        if (end == null) {
            return -upper.signum();
        }
        return comparator.compare(start, end);
    }

    public int compareEndToStart(T end, T start) {
        return -compareStartToEnd(start, end);
    }
}
