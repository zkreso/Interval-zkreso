package no.kreso.api;

public sealed interface NullSafeComparator<T> permits NullAsMaximum, NullAsMinimum, NullAsInfinity {
    int compareStart(T fst, T snd);
    int compareEnd(T fst, T snd);
    int compareStartToEnd(T start, T end);
}
