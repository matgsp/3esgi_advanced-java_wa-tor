package eductive.view;

import eductive.model.AnimalVisitor;
import eductive.model.Shark;
import eductive.model.Tuna;

import javafx.scene.paint.Color;

/** Picks the display color for each species through the model's visitor, never {@code instanceof}. */
final class SpeciesColors implements AnimalVisitor<Color> {

    static final Color EMPTY = Color.DARKBLUE;
    static final Color TUNA = Color.LIMEGREEN;
    static final Color SHARK = Color.CRIMSON;

    @Override
    public Color visitTuna(Tuna tuna) {
        return TUNA;
    }

    @Override
    public Color visitShark(Shark shark) {
        return SHARK;
    }
}
