package eductive.model;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/** The tuna/shark population at each of the last {@link WatorRules#HISTORY_LENGTH} turns. */
public final class PopulationHistory {

    public record Snapshot(int turn, int tunaCount, int sharkCount) {
    }

    private final Deque<Snapshot> snapshots = new ArrayDeque<>();

    void record(int turn, int tunaCount, int sharkCount) {
        snapshots.addLast(new Snapshot(turn, tunaCount, sharkCount));
        if (snapshots.size() > WatorRules.HISTORY_LENGTH) {
            snapshots.removeFirst();
        }
    }

    public List<Snapshot> getSnapshots() {
        return List.copyOf(snapshots);
    }
}
