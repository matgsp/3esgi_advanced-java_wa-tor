package eductive.view;

import java.util.Random;

import eductive.model.Sea;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 * Entry point: builds the sea, draws it and the stats panel, and advances the
 * simulation on a fixed-rate timer. Holds no simulation logic of its own.
 */
public final class WatorApp extends Application {

    private static final int TICKS_PER_SECOND = 10;

    @Override
    public void start(Stage stage) {
        Rectangle2D bounds = Screen.getPrimary().getBounds();
        StatsPanel statsPanel = new StatsPanel();
        int seaWidth = (int) ((bounds.getWidth() - statsPanel.getPrefWidth()) / SeaView.CELL_SIZE);
        int seaHeight = (int) (bounds.getHeight() / SeaView.CELL_SIZE);

        Random random = new Random();
        Sea sea = new Sea(seaWidth, seaHeight, random);
        SeaView seaView = new SeaView(sea);
        seaView.render(sea);
        statsPanel.update(sea.stats(), sea.getHistory());

        BorderPane root = new BorderPane();
        root.setCenter(seaView);
        root.setRight(statsPanel);
        root.setStyle("-fx-background-color: black;");

        Scene scene = new Scene(root, bounds.getWidth(), bounds.getHeight());

        boolean[] paused = {false};
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                paused[0] = !paused[0];
            } else if (event.getCode() == KeyCode.ESCAPE) {
                Platform.exit();
            }
        });

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1.0 / TICKS_PER_SECOND), event -> {
            if (paused[0]) {
                return;
            }
            Sea.Stats stats = sea.step(random);
            seaView.render(sea);
            statsPanel.update(stats, sea.getHistory());
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        stage.setTitle("Wa-Tor");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
