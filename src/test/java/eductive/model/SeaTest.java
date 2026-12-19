package eductive.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

public class SeaTest {

    @Test
    public void populationIsConservedEveryTurn() {
        Sea sea = new Sea(20, 20, new Random(1));

        for (int i = 0; i < 200; i++) {
            Sea.Stats stats = sea.step(new Random(i));
            assertEquals(20 * 20, stats.tunaCount() + stats.sharkCount() + stats.emptyCount());
        }
    }

    @Test
    public void noCellEverHoldsTwoAnimals() {
        Sea sea = new Sea(20, 20, new Random(2));

        for (int i = 0; i < 200; i++) {
            sea.step(new Random(i));
        }

        for (int row = 0; row < sea.getHeight(); row++) {
            for (int col = 0; col < sea.getWidth(); col++) {
                Animal animal = sea.animalAt(new Position(row, col));
                if (animal != null) {
                    assertEquals(new Position(row, col), animal.getPosition());
                }
            }
        }
    }

    @Test
    public void tunaFillTheSeaWithoutSharks() {
        Sea sea = new Sea(15, 15, new Random(3));
        removeAllMatching(sea, IS_SHARK);

        Sea.Stats stats = null;
        for (int i = 0; i < 2000; i++) {
            stats = sea.step(new Random(i));
        }

        assertEquals(0, stats.sharkCount());
        assertTrue(stats.emptyCount() < 15 * 15 * 0.05);
    }

    @Test
    public void sharksStarveWithoutTunaAfterThreeTurns() {
        Sea sea = new Sea(15, 15, new Random(4));
        removeAllMatching(sea, IS_TUNA);

        Sea.Stats stats = null;
        for (int i = 0; i < 3; i++) {
            stats = sea.step(new Random(i));
        }

        assertEquals(0, stats.sharkCount());
    }

    // Tells species apart through the model's visitor, never instanceof.
    private static final AnimalVisitor<Boolean> IS_SHARK = new AnimalVisitor<Boolean>() {
        @Override
        public Boolean visitTuna(Tuna tuna) {
            return false;
        }

        @Override
        public Boolean visitShark(Shark shark) {
            return true;
        }
    };

    private static final AnimalVisitor<Boolean> IS_TUNA = new AnimalVisitor<Boolean>() {
        @Override
        public Boolean visitTuna(Tuna tuna) {
            return true;
        }

        @Override
        public Boolean visitShark(Shark shark) {
            return false;
        }
    };

    private static void removeAllMatching(Sea sea, AnimalVisitor<Boolean> matches) {
        for (int row = 0; row < sea.getHeight(); row++) {
            for (int col = 0; col < sea.getWidth(); col++) {
                Animal animal = sea.animalAt(new Position(row, col));
                if (animal != null && animal.accept(matches)) {
                    sea.removeAnimal(animal);
                }
            }
        }
    }
}
