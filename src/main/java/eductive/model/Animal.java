package eductive.model;

import java.util.Random;

/**
 * A creature living in the sea. {@link #act} is the turn skeleton shared by
 * every species (move, age, check survival, maybe reproduce); subclasses only
 * supply the species-specific pieces, so the sea never has to ask an animal
 * what kind it is.
 */
public abstract class Animal {

    private Position position;
    private int reproductionClock;

    protected Animal(Position position) {
        this.position = position;
    }

    public final Position getPosition() {
        return position;
    }

    final void setPosition(Position position) {
        this.position = position;
    }

    public final void act(Sea sea, Random random) {
        Position birthCell = getPosition();
        boolean moved = move(sea, random);
        reproductionClock++;

        if (!surviveHunger(sea)) {
            return;
        }

        if (moved && reproductionClock >= reproductionPeriod()) {
            sea.placeAnimal(spawnOffspring(birthCell), birthCell);
            reproductionClock = 0;
        }
    }

    /** Attempts to move (and, for predators, to hunt); returns whether it moved. */
    protected abstract boolean move(Sea sea, Random random);

    /** Hook for species that can starve. Returns false if the animal just died. */
    protected boolean surviveHunger(Sea sea) {
        return true;
    }

    abstract int reproductionPeriod();

    abstract Animal spawnOffspring(Position birthPosition);

    abstract boolean isEdible();

    public abstract <T> T accept(AnimalVisitor<T> visitor);
}
