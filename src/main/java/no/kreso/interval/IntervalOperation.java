package no.kreso.interval;

public interface IntervalOperation<T> {

    default <U extends NullSafeIntervalType<U>> T apply(U fst, U snd) {
        return switch (fst) {
            case NullSafeIntervalType.LeftBound leftBound -> apply(leftBound, (NullSafeIntervalType.LeftBound) snd);
            case NullSafeIntervalType.RightBound rightBound -> apply(rightBound, (NullSafeIntervalType.RightBound) snd);
            case NullSafeIntervalType.Unbound unbound -> apply(unbound, (NullSafeIntervalType.Unbound) snd);
        };
    }

    T apply(NullSafeIntervalType.LeftBound fst, NullSafeIntervalType.LeftBound snd);
    T apply(NullSafeIntervalType.RightBound fst, NullSafeIntervalType.RightBound snd);
    T apply(NullSafeIntervalType.Unbound fst, NullSafeIntervalType.Unbound snd);

}
