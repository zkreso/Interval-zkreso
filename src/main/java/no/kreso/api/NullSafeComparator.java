package no.kreso.api;

public interface NullSafeComparator<T> {
    int compareStart(T fst, T snd);
    int compareEnd(T fst, T snd);
    int compareStartToEnd(T start, T end);
}
