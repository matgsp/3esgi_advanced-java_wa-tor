package eductive.model;

/** Counts tuna and sharks by visiting each animal, without ever checking its type. */
public final class Census implements AnimalVisitor<Void> {

    private int tunaCount;
    private int sharkCount;

    @Override
    public Void visitTuna(Tuna tuna) {
        tunaCount++;
        return null;
    }

    @Override
    public Void visitShark(Shark shark) {
        sharkCount++;
        return null;
    }

    public int getTunaCount() {
        return tunaCount;
    }

    public int getSharkCount() {
        return sharkCount;
    }
}
