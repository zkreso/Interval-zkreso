package no.kreso.operations;

public enum NullInterpretation {

    POSITIVE_INFINITY(1),
    NEGATIVE_INFINITY(-1);

    private final int signum;

    NullInterpretation(int signum) {
        this.signum = signum;
    }

    public int signum() {
        return signum;
    }
}
