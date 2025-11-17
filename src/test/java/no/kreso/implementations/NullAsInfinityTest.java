package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;
import no.kreso.api.NullSafeInterval;
import no.kreso.api.Interval;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class NullAsInfinityTest {

    NullSafeComparator<LocalDate> dateComparator = new NullAsInfinity<>(Comparator.<LocalDate>naturalOrder());
    NullSafeComparator<Integer> integerComparator = new NullAsInfinity<>(Comparator.<Integer>naturalOrder());
    NullSafeComparator<Integer> integerReversed = new NullAsInfinity<>(Comparator.<Integer>reverseOrder());

    public record TestParams<T>(NullSafeComparator<T> bound, T five, T ten, T eleven, T twenty) {
        public NullSafeInterval<T> createInterval(T start, T end) {
            return new NullSafeInterval.NullSafeIntervalDefault<>(start, end, bound);
        }
    }

    @Test
    public void testDate() {
        TestParams<LocalDate> testParams = new TestParams<>(
                dateComparator,
                LocalDate.of(2025, 2, 5),
                LocalDate.of(2025, 2, 10),
                LocalDate.of(2025, 2, 11),
                LocalDate.of(2025, 2, 20));
        runTests(testParams);
    }

    @Test
    public void testInteger() {
        TestParams<Integer> testParams = new TestParams<>(integerComparator, 5, 10, 11, 20);
        runTests(testParams);
    }

    @Test
    public void testIntegerReverse() {
        TestParams<Integer> testParams = new TestParams<>(integerReversed, 20, 11, 10, 5);
        runTests(testParams);
    }

    public <T> void runTests(TestParams<T> testParams) {
        creation(testParams);
        creationWithNull(testParams);
        creationWithReversedParameters(testParams);
        subsetOf(testParams);
        union(testParams);
        unionDisjoint(testParams);
        intersection(testParams);
    }

    public <T> void creation(TestParams<T> testParams) {
        Interval<T> interval = testParams.createInterval(testParams.five, testParams.ten);
        assertEquals(interval.start(), testParams.five);
        assertEquals(interval.end(), testParams.ten);
    }

    public <T> void creationWithNull(TestParams<T> testParams) {
        NullSafeInterval<T> interval;

        interval = testParams.createInterval(null, testParams.ten);
        assertNull(interval.start());
        assertEquals(interval.end(), testParams.ten);
        assertFalse(interval.isEmpty());

        interval = testParams.createInterval(testParams.ten, null);
        assertEquals(interval.start(), testParams.ten);
        assertNull(interval.end());
        assertFalse(interval.isEmpty());

        interval = testParams.createInterval(null, null);
        assertNull(interval.start());
        assertNull(interval.end());
        assertFalse(interval.isEmpty());
    }

    public <T> void creationWithReversedParameters(TestParams<T> testParams) {
        NullSafeInterval<T> interval;

        interval = testParams.createInterval(testParams.ten, testParams.five);
        assertTrue(interval.isEmpty());

        interval = testParams.createInterval(testParams.five, testParams.five);
        assertTrue(interval.isEmpty());

        interval = testParams.createInterval(testParams.ten, null);
        assertFalse(interval.isEmpty());

        interval = testParams.createInterval(null, testParams.ten);
        assertFalse(interval.isEmpty());
    }

    public <T> void subsetOf(TestParams<T> testParams) {
        NullSafeInterval<T> emptySet = testParams.createInterval(testParams.five, testParams.five);
        NullSafeInterval<T> interval;

        // 1. A set is always a subset of itself
        // 2. The empty set is a subset of all other sets
        // 3. The empty set has only the empty set as a subset
        interval = testParams.createInterval(testParams.five, testParams.ten);
        assertTrue(interval.subsetOf(interval));
        assertTrue(emptySet.subsetOf(emptySet));
        assertTrue(emptySet.subsetOf(interval));
        assertFalse(interval.subsetOf(emptySet));

        interval = testParams.createInterval(testParams.five, null);
        assertTrue(interval.subsetOf(interval));
        assertTrue(emptySet.subsetOf(interval));
        assertFalse(interval.subsetOf(emptySet));

        interval = testParams.createInterval(null, testParams.five);
        assertTrue(interval.subsetOf(interval));
        assertTrue(emptySet.subsetOf(interval));
        assertFalse(interval.subsetOf(emptySet));

        interval = testParams.createInterval(null, null);
        assertTrue(interval.subsetOf(interval));
        assertTrue(emptySet.subsetOf(interval));
        assertFalse(interval.subsetOf(emptySet));

        interval = testParams.createInterval(testParams.twenty, testParams.twenty);
        assertTrue(interval.subsetOf(interval));
        assertTrue(emptySet.subsetOf(interval));
        assertTrue(interval.subsetOf(emptySet));
    }

    public <T> void union(TestParams<T> testParams) {
        NullSafeInterval<T> interval;
        Interval<T> other;
        Optional<NullSafeInterval<T>> union;

        interval = testParams.createInterval(testParams.five, testParams.ten);
        other = Interval.of(testParams.ten, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertEquals(union.get().start(), testParams.five);
        assertEquals(union.get().end(), testParams.twenty);

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(testParams.ten, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertNull(union.get().start());
        assertEquals(union.get().end(), testParams.twenty);

        interval = testParams.createInterval(testParams.five, testParams.ten);
        other = Interval.of(null, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertNull(union.get().start());
        assertEquals(union.get().end(), testParams.twenty);

        interval = testParams.createInterval(testParams.five, null);
        other = Interval.of(testParams.ten, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertEquals(union.get().start(), testParams.five);
        assertNull(union.get().end());

        interval = testParams.createInterval(testParams.five, testParams.ten);
        other = Interval.of(testParams.ten, null);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertEquals(union.get().start(), testParams.five);
        assertNull(union.get().end());

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(testParams.ten, null);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertNull(union.get().end());
        assertNull(union.get().start());

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(null, null);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertNull(union.get().end());
        assertNull(union.get().start());

        interval = testParams.createInterval(null, null);
        other = Interval.of(null, null);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertNull(union.get().end());
        assertNull(union.get().start());

        interval = testParams.createInterval(testParams.five, testParams.five);
        other = Interval.of(testParams.twenty, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isEmpty());

        interval = testParams.createInterval(testParams.five, testParams.five);
        other = Interval.of(testParams.ten, testParams.eleven);
        union = interval.union(other);
        assertTrue(union.isPresent());
        assertEquals(union.get().start(), testParams.ten);
        assertEquals(union.get().end(), testParams.eleven);
    }

    public <T> void unionDisjoint(TestParams<T> testParams) {
        NullSafeInterval<T> interval;
        Interval<T> other;
        Optional<NullSafeInterval<T>> union;

        // Unions of disjoint intervals should return an empty optional
        // Also make sure that it is exclusive
        interval = testParams.createInterval(testParams.five, testParams.ten);
        other = Interval.of(testParams.eleven, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isEmpty());

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(testParams.eleven, testParams.twenty);
        union = interval.union(other);
        assertTrue(union.isEmpty());

        interval = testParams.createInterval(testParams.five, testParams.ten);
        other = Interval.of(testParams.eleven, null);
        union = interval.union(other);
        assertTrue(union.isEmpty());

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(testParams.eleven, null);
        union = interval.union(other);
        assertTrue(union.isEmpty());
    }

    public <T> void intersection(TestParams<T> testParams) {
        NullSafeInterval<T> interval;
        Interval<T> other;
        NullSafeInterval<T> intersection;

        interval = testParams.createInterval(testParams.five, testParams.eleven);
        other = Interval.of(testParams.ten, testParams.twenty);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.ten);
        assertEquals(intersection.end(), testParams.eleven);

        interval = testParams.createInterval(null, testParams.eleven);
        other = Interval.of(testParams.ten, testParams.twenty);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.ten);
        assertEquals(intersection.end(), testParams.eleven);

        interval = testParams.createInterval(testParams.five, testParams.eleven);
        other = Interval.of(testParams.ten, null);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.ten);
        assertEquals(intersection.end(), testParams.eleven);

        interval = testParams.createInterval(null, testParams.eleven);
        other = Interval.of(testParams.ten, null);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.ten);
        assertEquals(intersection.end(), testParams.eleven);

        interval = testParams.createInterval(testParams.five, null);
        other = Interval.of(testParams.ten, testParams.twenty);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.ten);
        assertEquals(intersection.end(), testParams.twenty);

        interval = testParams.createInterval(testParams.five, testParams.eleven);
        other = Interval.of(null, testParams.twenty);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.five);
        assertEquals(intersection.end(), testParams.eleven);

        interval = testParams.createInterval(testParams.five, null);
        other = Interval.of(null, testParams.twenty);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.five);
        assertEquals(intersection.end(), testParams.twenty);

        interval = testParams.createInterval(null, null);
        other = Interval.of(null, testParams.twenty);
        intersection = interval.intersection(other);
        assertNull(intersection.start());
        assertEquals(intersection.end(), testParams.twenty);

        interval = testParams.createInterval(testParams.five, null);
        other = Interval.of(null, null);
        intersection = interval.intersection(other);
        assertEquals(intersection.start(), testParams.five);
        assertNull(intersection.end());

        interval = testParams.createInterval(null, null);
        other = Interval.of(null, null);
        intersection = interval.intersection(other);
        assertNull(intersection.start());
        assertNull(intersection.end());

        interval = testParams.createInterval(null, testParams.ten);
        other = Interval.of(testParams.ten, null);
        intersection = interval.intersection(other);
        assertTrue(intersection.isEmpty());
    }
}