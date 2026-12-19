package eductive.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * The borderless grid of cells. Owns every rule about the world itself
 * (neighbors, occupancy, movement) while each {@link Animal} decides its own
 * behavior; the sea never inspects what species an animal is.
 */
public final class Sea {

    public record Stats(int turn, int tunaCount, int sharkCount, int emptyCount) {
    }

    private final int width;
    private final int height;
    private final Animal[][] grid;
    private final PopulationHistory history = new PopulationHistory();
    private int turn;

    public Sea(int width, int height, Random random) {
        this.width = width;
        this.height = height;
        this.grid = new Animal[height][width];
        populate(random);
        history.record(turn, census().getTunaCount(), census().getSharkCount());
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getTurn() {
        return turn;
    }

    public PopulationHistory getHistory() {
        return history;
    }

    public Animal animalAt(Position position) {
        return grid[position.row()][position.col()];
    }

    public Stats stats() {
        Census census = census();
        int tunaCount = census.getTunaCount();
        int sharkCount = census.getSharkCount();
        return new Stats(turn, tunaCount, sharkCount, width * height - tunaCount - sharkCount);
    }

    /** Advances the world by one turn: every animal acts exactly once, in random order. */
    public Stats step(Random random) {
        List<Animal> actors = allAnimals().collect(Collectors.toCollection(ArrayList::new));
        Collections.shuffle(actors, random);
        for (Animal animal : actors) {
            if (isAlive(animal)) {
                animal.act(this, random);
            }
        }
        turn++;

        Stats stats = stats();
        history.record(stats.turn(), stats.tunaCount(), stats.sharkCount());
        return stats;
    }

    List<Position> neighborsOf(Position position) {
        int row = position.row();
        int col = position.col();
        return List.of(
                wrap(row - 1, col),
                wrap(row + 1, col),
                wrap(row, col - 1),
                wrap(row, col + 1));
    }

    boolean isEmpty(Position position) {
        return animalAt(position) == null;
    }

    boolean moveToRandomEmptyNeighbor(Animal animal, Random random) {
        List<Position> emptyNeighbors = neighborsOf(animal.getPosition()).stream()
                .filter(this::isEmpty)
                .collect(Collectors.toList());
        if (emptyNeighbors.isEmpty()) {
            return false;
        }
        moveAnimal(animal, emptyNeighbors.get(random.nextInt(emptyNeighbors.size())));
        return true;
    }

    Optional<Position> preyNeighbor(Position position, Random random) {
        List<Position> preyPositions = neighborsOf(position).stream()
                .filter(p -> animalAt(p) != null && animalAt(p).isEdible())
                .collect(Collectors.toList());
        if (preyPositions.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(preyPositions.get(random.nextInt(preyPositions.size())));
    }

    void devour(Animal predator, Position preyPosition) {
        removeAnimal(animalAt(preyPosition));
        moveAnimal(predator, preyPosition);
    }

    void moveAnimal(Animal animal, Position to) {
        Position from = animal.getPosition();
        grid[from.row()][from.col()] = null;
        grid[to.row()][to.col()] = animal;
        animal.setPosition(to);
    }

    void removeAnimal(Animal animal) {
        Position position = animal.getPosition();
        if (grid[position.row()][position.col()] == animal) {
            grid[position.row()][position.col()] = null;
        }
    }

    void placeAnimal(Animal animal, Position at) {
        grid[at.row()][at.col()] = animal;
        animal.setPosition(at);
    }

    private boolean isAlive(Animal animal) {
        Position position = animal.getPosition();
        return grid[position.row()][position.col()] == animal;
    }

    private Position wrap(int row, int col) {
        return new Position(Math.floorMod(row, height), Math.floorMod(col, width));
    }

    private Census census() {
        Census census = new Census();
        allAnimals().forEach(animal -> animal.accept(census));
        return census;
    }

    private Stream<Animal> allAnimals() {
        return Arrays.stream(grid).flatMap(Arrays::stream).filter(Objects::nonNull);
    }

    private void populate(Random random) {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                positions.add(new Position(row, col));
            }
        }
        Collections.shuffle(positions, random);

        int tunaCount = (int) Math.round(positions.size() * WatorRules.INITIAL_TUNA_RATIO);
        int sharkCount = (int) Math.round(positions.size() * WatorRules.INITIAL_SHARK_RATIO);

        int index = 0;
        for (int i = 0; i < tunaCount; i++, index++) {
            placeAnimal(new Tuna(positions.get(index)), positions.get(index));
        }
        for (int i = 0; i < sharkCount; i++, index++) {
            placeAnimal(new Shark(positions.get(index)), positions.get(index));
        }
    }
}
