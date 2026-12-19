package eductive.model;

import java.util.Random;

/** Moves to an empty neighboring cell and breeds regularly. Never starves. */
public final class Tuna extends Animal {

    public Tuna(Position position) {
        super(position);
    }

    @Override
    protected boolean move(Sea sea, Random random) {
        return sea.moveToRandomEmptyNeighbor(this, random);
    }

    @Override
    int reproductionPeriod() {
        return WatorRules.TUNA_REPRODUCTION_PERIOD;
    }

    @Override
    Animal spawnOffspring(Position birthPosition) {
        return new Tuna(birthPosition);
    }

    @Override
    boolean isEdible() {
        return true;
    }

    @Override
    public <T> T accept(AnimalVisitor<T> visitor) {
        return visitor.visitTuna(this);
    }
}
