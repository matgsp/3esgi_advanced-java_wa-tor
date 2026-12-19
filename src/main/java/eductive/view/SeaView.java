package eductive.view;

import eductive.model.Animal;
import eductive.model.Position;
import eductive.model.Sea;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Draws the grid: one filled square per cell, colored by what (if anything) lives there. */
final class SeaView extends Canvas {

    static final int CELL_SIZE = 10;

    private final SpeciesColors speciesColors = new SpeciesColors();

    SeaView(Sea sea) {
        super(sea.getWidth() * CELL_SIZE, sea.getHeight() * CELL_SIZE);
    }

    void render(Sea sea) {
        GraphicsContext gc = getGraphicsContext2D();
        for (int row = 0; row < sea.getHeight(); row++) {
            for (int col = 0; col < sea.getWidth(); col++) {
                Animal animal = sea.animalAt(new Position(row, col));
                Color color = animal == null ? SpeciesColors.EMPTY : animal.accept(speciesColors);
                gc.setFill(color);
                gc.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }
}
