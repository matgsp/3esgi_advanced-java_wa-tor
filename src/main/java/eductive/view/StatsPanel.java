package eductive.view;

import eductive.model.PopulationHistory;
import eductive.model.Sea;

import javafx.geometry.Insets;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/** The right-hand panel: turn/population counters and a chart of the last 300 turns. */
final class StatsPanel extends VBox {

    private final Label turnLabel = new Label();
    private final Label tunaLabel = new Label();
    private final Label sharkLabel = new Label();
    private final Label emptyLabel = new Label();
    private final XYChart.Series<Number, Number> tunaSeries = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> sharkSeries = new XYChart.Series<>();

    StatsPanel() {
        setPadding(new Insets(10));
        setSpacing(8);
        setPrefWidth(260);
        getStyleClass().add("stats-panel");
        getStylesheets().add(getClass().getResource("/wator.css").toExternalForm());

        tunaSeries.setName("Thons");
        sharkSeries.setName("Requins");

        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Tour");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Population");
        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis);
        chart.getData().addAll(tunaSeries, sharkSeries);
        chart.setCreateSymbols(false);
        chart.setAnimated(false);
        chart.setPrefHeight(300);

        getChildren().addAll(turnLabel, tunaLabel, sharkLabel, emptyLabel, chart);
    }

    void update(Sea.Stats stats, PopulationHistory history) {
        turnLabel.setText("Tour : " + stats.turn());
        tunaLabel.setText("Thons : " + stats.tunaCount());
        sharkLabel.setText("Requins : " + stats.sharkCount());
        emptyLabel.setText("Cases vides : " + stats.emptyCount());

        tunaSeries.getData().clear();
        sharkSeries.getData().clear();
        for (PopulationHistory.Snapshot snapshot : history.getSnapshots()) {
            tunaSeries.getData().add(new XYChart.Data<>(snapshot.turn(), snapshot.tunaCount()));
            sharkSeries.getData().add(new XYChart.Data<>(snapshot.turn(), snapshot.sharkCount()));
        }
    }
}
