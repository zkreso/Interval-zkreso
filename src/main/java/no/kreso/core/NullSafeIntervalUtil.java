package no.kreso.core;

import no.kreso.api.Interval;
import no.kreso.api.NullSafeComparator;

import java.util.Optional;

public enum NullSafeIntervalUtil {

    ; // no members necessary

    public static <T> boolean isEmpty(Interval<T> interval, NullSafeComparator<T> comparator) {
        return comparator.compareStartToEnd(interval.start(), interval.end()) >= 0;
    }

    public static <T> boolean subsetOf(Interval<T> left, Interval<T> right, NullSafeComparator<T> comparator) {
        if (isEmpty(left, comparator)) {
            return true;
        }
        if (isEmpty(right, comparator)) {
            return false;
        }
        return comparator.compareStart(left.start(), right.start()) >= 0 && comparator.compareEnd(left.end(), right.end()) <= 0;
    }

    public static <T> Interval<T> intersection(
            Interval<T> left,
            Interval<T> right,
            NullSafeComparator<T> comparator
    ) {
        if (isEmpty(left, comparator)) {
            return left;
        }
        if (isEmpty(right, comparator)) {
            return right;
        }
        T maxStart = comparator.compareStart(left.start(), right.start()) > 0 ? left.start() : right.start();
        T minEnd = comparator.compareEnd(left.end(), right.end()) < 0 ? left.end() : right.end();
        return Interval.of(maxStart, minEnd);
    }

    public static <T> Optional<Interval<T>> union(Interval<T> left, Interval<T> right, NullSafeComparator<T> comparator) {
        if (isEmpty(left, comparator)) {
            return isEmpty(right, comparator) ? Optional.empty() : Optional.of(right);
        }
        if (isEmpty(right, comparator)) {
            return isEmpty(left, comparator) ? Optional.empty() : Optional.of(left);
        }
        boolean rightStartsAfterLeftEnds = comparator.compareStartToEnd(right.start(), left.end()) > 0;
        boolean leftStartsAfterRightEnds = comparator.compareStartToEnd(left.start(), right.end()) > 0;
        if (rightStartsAfterLeftEnds || leftStartsAfterRightEnds) {
            return Optional.empty(); // Disjoint non-empty intervals
        }
        T minStart = comparator.compareStart(left.start(), right.start()) < 0 ? left.start() : right.start();
        T maxEnd = comparator.compareEnd(left.end(), right.end()) > 0 ? left.end() : right.end();
        return Optional.of(Interval.of(minStart, maxEnd));
    }
}
