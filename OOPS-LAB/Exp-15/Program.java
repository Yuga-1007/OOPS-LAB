package com.studyopedia;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.util.Random;

public class Javayuga extends Application {
    private static final int MAX_DATA_POINTS = 20;
    private int timeTick = 0;
    private XYChart.Series<Number, Number> aaplSeries;
    private XYChart.Series<Number, Number> googlSeries;
    private Timeline timeline;
    private Random random = new Random();
    private boolean simulateErrorNextTick = false;
    private Label statusLabel;
    private Label priceLabel;
    private Button startBtn;
    private Button pauseBtn;
    private Button stopBtn;
    private Button triggerErrorBtn;
    private double aaplPrice = 175.00;
    private double googlPrice = 150.00;

    @Override
    public void start(Stage stage) {
        stage.setTitle("YUGASHREE - 2117250020530");

        final NumberAxis xAxis = new NumberAxis(0, MAX_DATA_POINTS, 2);
        final NumberAxis yAxis = new NumberAxis(100, 220, 10);
        xAxis.setLabel("Time (Seconds)");
        yAxis.setLabel("Stock Price ($)");

        // Allow bounds to mutate dynamically as the window shifts data items
        xAxis.setAutoRanging(false);

        final LineChart<Number, Number> stockChart = new LineChart<>(xAxis, yAxis);
        stockChart.setTitle("Real-Time Multi-Stock Market Tracker");

        aaplSeries = new XYChart.Series<>();
        aaplSeries.setName("Apple Inc. (AAPL)");
        googlSeries = new XYChart.Series<>();
        googlSeries.setName("Alphabet Inc. (GOOGL)");

        stockChart.getData().addAll(aaplSeries, googlSeries);

        statusLabel = new Label("Status: IDLE");
        statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #555;");

        priceLabel = new Label("AAPL: $-- | GOOGL: $--");
        priceLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #111;");

        startBtn = new Button("Start");
        pauseBtn = new Button("Pause");
        stopBtn = new Button("Stop");
        triggerErrorBtn = new Button("Simulate Failure");

        startBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        pauseBtn.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-weight: bold;");
        stopBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold;");
        triggerErrorBtn.setStyle("-fx-background-color: #757575; -fx-text-fill: white; -fx-font-weight: bold;");

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            try {
                if (simulateErrorNextTick) {
                    simulateErrorNextTick = false;
                    throw new RuntimeException("Live market data stream disconnected.");
                }
                aaplPrice += (random.nextDouble() * 4.0) - 2.0;
                googlPrice += (random.nextDouble() * 4.0) - 2.0;

                aaplSeries.getData().add(new XYChart.Data<>(timeTick, aaplPrice));
                googlSeries.getData().add(new XYChart.Data<>(timeTick, googlPrice));
                timeTick++;

                priceLabel.setText(String.format("AAPL: $%.2f | GOOGL: $%.2f", aaplPrice, googlPrice));
                statusLabel.setText("Status: RUNNING (Tick: " + timeTick + ")");
                statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: green;");

                if (aaplSeries.getData().size() > MAX_DATA_POINTS) {
                    aaplSeries.getData().remove(0);
                    googlSeries.getData().remove(0);
                    xAxis.setLowerBound(xAxis.getLowerBound() + 1);
                    xAxis.setUpperBound(xAxis.getUpperBound() + 1);
                }
            } catch (Exception e) {
                timeline.stop();
                statusLabel.setText("Error: Unable to retrieve data.");
                statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: red;");
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);

        startBtn.setOnAction(e -> {
            if (timeline.getStatus() != Timeline.Status.RUNNING) {
                timeline.play();
                statusLabel.setText("Status: RUNNING");
                statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: green;");
            }
        });

        pauseBtn.setOnAction(e -> {
            if (timeline.getStatus() == Timeline.Status.RUNNING) {
                timeline.pause();
                statusLabel.setText("Status: PAUSED");
                statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #FF9800;");
            }
        });

        stopBtn.setOnAction(e -> {
            timeline.stop();
            timeTick = 0;
            aaplPrice = 175.00; // Reset starting prices
            googlPrice = 150.00;
            aaplSeries.getData().clear();
            googlSeries.getData().clear();
            xAxis.setLowerBound(0);
            xAxis.setUpperBound(MAX_DATA_POINTS);
            priceLabel.setText("AAPL: $-- | GOOGL: $--");
            statusLabel.setText("Status: STOPPED / CLEARED");
            statusLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: red;");
        });

        triggerErrorBtn.setOnAction(e -> {
            simulateErrorNextTick = true;
        });

        HBox buttonBox = new HBox(10, startBtn, pauseBtn, stopBtn, triggerErrorBtn);
        buttonBox.setAlignment(Pos.CENTER);

        VBox controlBox = new VBox(10, statusLabel, priceLabel, buttonBox);
        controlBox.setAlignment(Pos.CENTER);
        controlBox.setPadding(new Insets(10));

        VBox root = new VBox(15, stockChart, controlBox);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f8f9fa;");

        Scene scene = new Scene(root, 900, 650);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
