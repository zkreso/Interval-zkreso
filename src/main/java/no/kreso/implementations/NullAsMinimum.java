package no.kreso.implementations;

import no.kreso.api.NullSafeComparator;

import java.util.Comparator;

public record NullAsMinimum<T>(Comparator<T> comparator) implements NullSafeComparator<T> {

    public NullAsMinimum(Comparator<T> comparator) {
        this.comparator = Comparator.nullsFirst(comparator);
    }

    @Override
    public int compareStart(T fst, T snd) {
        return comparator.compare(fst, snd);
    }

    @Override
    public int compareEnd(T fst, T snd) {
        return comparator.compare(fst, snd);
    }

    @Override
    public int compareStartToEnd(T start, T end) {
        return comparator.compare(start, end);
    }
}
