package com.studyopedia;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.File;

public class Javayuga extends Application {
    private MediaPlayer mp;
    private MediaView mv = new MediaView();
    private TextField path = new TextField("");
    private Slider slider = new Slider();
    private Label status = new Label("Status: Stopped");
    private String loaded = "";

    @Override
    public void start(Stage stage) {
        String titleText = "Basic Media Player – YUGASHREE R  (2117250020530)";
        stage.setTitle(titleText);
        Label lblTitle = new Label(titleText);
        lblTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: white;");

        mv.setFitWidth(400);
        mv.setFitHeight(220);
        mv.setPreserveRatio(true);

        Button browse = new Button("Browse");
        Button play = new Button("Play");
        Button pause = new Button("Pause");
        Button stop = new Button("Stop");

        HBox pathRow = new HBox(10);
        pathRow.getChildren().addAll(path, browse);
        path.setPrefWidth(300);

        VBox topContainer = new VBox(10);
        topContainer.setPadding(new Insets(10));
        topContainer.getChildren().addAll(lblTitle, pathRow);

        HBox controlRow = new HBox(10);
        controlRow.setAlignment(Pos.CENTER);
        controlRow.getChildren().addAll(play, pause, stop);

        status.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");

        VBox bottomContainer = new VBox(10);
        bottomContainer.setPadding(new Insets(10));
        bottomContainer.setAlignment(Pos.CENTER);
        bottomContainer.getChildren().addAll(slider, controlRow, status);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #222222;");
        root.setTop(topContainer);
        root.setCenter(mv);
        root.setBottom(bottomContainer);

        browse.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open Media File");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Media Files (*.mp4, *.mp3, *.wav)", "*.mp4", "*.mp3", "*.wav"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
            );
            File f = fileChooser.showOpenDialog(stage);
            if (f != null) {
                path.setText(f.getAbsolutePath());
                loadMedia(f.getAbsolutePath());
            }
        });

        play.setOnAction(e -> {
            if (mp == null || !path.getText().trim().equals(loaded)) {
                loadMedia(path.getText());
            }
            // Handled potential casing anomalies by matching with uppercase logic or local status string
            if (mp != null && ("Status: Ready".equals(status.getText()) || "Status: PAUSED".equals(status.getText()) || "Status: STOPPED".equals(status.getText()))) {
                mp.play();
                status.setText("Status: PLAYING");
            }
        });

        pause.setOnAction(e -> {
            if (mp != null && mp.getStatus() == MediaPlayer.Status.PLAYING) {
                mp.pause();
                status.setText("Status: PAUSED");
            }
        });

        stop.setOnAction(e -> {
            if (mp != null) {
                mp.stop();
                mp.seek(Duration.ZERO);
                slider.setValue(0);
                status.setText("Status: STOPPED");
            }
        });

        Scene scene = new Scene(root, 450, 400);
        stage.setScene(scene);
        stage.show();
    }

    private void loadMedia(String filePath) {
        try {
            if (mp != null) {
                mp.dispose();
                mp = null;
            }
            
            File file = new File(filePath);
            if (!file.exists()) {
                status.setText("Error: File not found.");
                return;
            }
            
            String name = file.getName().toLowerCase();
            if (!(name.endsWith(".mp4") || name.endsWith(".mp3") || name.endsWith(".wav"))) {
                status.setText("Status: Invalid file format.");
                return;
            }
            
            Media media = new Media(file.toURI().toString());
            mp = new MediaPlayer(media);
            mv.setMediaPlayer(mp);
            loaded = filePath;
            status.setText("Status: Ready");

            mp.currentTimeProperty().addListener((ch, oldTime, newTime) -> {
                if (mp.getTotalDuration() != null) {
                    slider.setValue((newTime.toMillis() / mp.getTotalDuration().toMillis()) * 100);
                }
            });
        } catch (Exception ex) {
            status.setText("Error: Unable to load media file.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
