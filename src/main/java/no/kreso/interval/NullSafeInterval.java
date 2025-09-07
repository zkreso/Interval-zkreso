package no.kreso.interval;

import static no.kreso.interval.NullSafeInterval.LeftBound;
import static no.kreso.interval.NullSafeInterval.RightBound;
import static no.kreso.interval.NullSafeInterval.Unbound;

public sealed interface NullSafeInterval<T, SELF extends NullSafeInterval<T, SELF>> permits LeftBound, RightBound, Unbound {

    T start();
    T end();

    <U> U accept(IntervalBiFunction<U> operation, SELF other);
    <U> U accept(IntervalFunction<U> operation);
    void accept(IntervalConsumer operation);

    record LeftBound<T>(T start, T end) implements NullSafeInterval<T, LeftBound<T>> {
        @Override
        public <U> U accept(IntervalBiFunction<U> operation, LeftBound<T> other) {
            return operation.apply(this, other);
        }
        @Override
        public <U> U accept(IntervalFunction<U> operation) {
            return operation.apply(this);
        }
        @Override
        public void accept(IntervalConsumer operation) {
            operation.apply(this);
        };
    }
    record RightBound<T>(T start, T end) implements NullSafeInterval<T, RightBound<T>> {
        @Override
        public <U> U accept(IntervalBiFunction<U> operation, RightBound<T> other) {
            return operation.apply(this, other);
        }
        @Override
        public <U> U accept(IntervalFunction<U> operation) {
            return operation.apply(this);
        }
        @Override
        public void accept(IntervalConsumer operation) {
            operation.apply(this);
        };
    }
    record Unbound<T>(T start, T end) implements NullSafeInterval<T, Unbound<T>> {
        @Override
        public <U> U accept(IntervalBiFunction<U> operation, Unbound<T> other) {
            return operation.apply(this, other);
        }
        @Override
        public <U> U accept(IntervalFunction<U> operation) {
            return operation.apply(this);
        }
        @Override
        public void accept(IntervalConsumer operation) {
            operation.apply(this);
        };
    }
}
