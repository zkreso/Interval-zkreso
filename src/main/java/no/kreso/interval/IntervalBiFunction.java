package no.kreso.interval;

public interface IntervalBiFunction<T> {

    default <U, S extends NullSafeInterval<U, S>> T apply(S fst, S snd) {
        return fst.accept(this, snd);
    }

    <U> T apply(NullSafeInterval.LeftBound<U> fst, NullSafeInterval.LeftBound<U> snd);
    <U> T apply(NullSafeInterval.RightBound<U> fst, NullSafeInterval.RightBound<U> snd);
    <U> T apply(NullSafeInterval.Unbound<U> fst, NullSafeInterval.Unbound<U> snd);

}
