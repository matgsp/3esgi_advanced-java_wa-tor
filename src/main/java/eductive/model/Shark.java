package eductive.model;

import java.util.Optional;
import java.util.Random;

/** Hunts tuna in neighboring cells, falls back to random moves, and starves without food. */
public final class Shark extends Animal {

    private int hungerClock;

    public Shark(Position position) {
        super(position);
    }

    @Override
    protected boolean move(Sea sea, Random random) {
        Optional<Position> prey = sea.preyNeighbor(getPosition(), random);
        if (prey.isPresent()) {
            sea.devour(this, prey.get());
            hungerClock = 0;
            return true;
        }

        hungerClock++;
        return sea.moveToRandomEmptyNeighbor(this, random);
    }

    @Override
    protected boolean surviveHunger(Sea sea) {
        if (hungerClock >= WatorRules.SHARK_STARVATION_PERIOD) {
            sea.removeAnimal(this);
            return false;
        }
        return true;
    }

    @Override
    int reproductionPeriod() {
        return WatorRules.SHARK_REPRODUCTION_PERIOD;
    }

    @Override
    Animal spawnOffspring(Position birthPosition) {
        return new Shark(birthPosition);
    }

    @Override
    boolean isEdible() {
        return false;
    }

    @Override
    public <T> T accept(AnimalVisitor<T> visitor) {
        return visitor.visitShark(this);
    }
}
