package eductive.model;

/** Every tunable number of the simulation, named once. */
public final class WatorRules {

    public static final int TUNA_REPRODUCTION_PERIOD = 3;
    public static final int SHARK_REPRODUCTION_PERIOD = 10;
    public static final int SHARK_STARVATION_PERIOD = 3;
    public static final double INITIAL_TUNA_RATIO = 0.30;
    public static final double INITIAL_SHARK_RATIO = 0.03;
    public static final int HISTORY_LENGTH = 300;

    private WatorRules() {
    }
}
