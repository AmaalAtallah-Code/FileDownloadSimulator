package com.amaal.filedownloadsimulator;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FileDownloadSimulator extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("File Download Simulator");

        VBox mainLayout = new VBox(20);
        mainLayout.setPadding(new Insets(25));
        mainLayout.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Simultaneous File Downloader");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        mainLayout.getChildren().add(titleLabel);

        HBox file1Row = createDownloadRow("File_1.zip");
        HBox file2Row = createDownloadRow("File_2.mp4");
        HBox file3Row = createDownloadRow("File_3.pdf");

        mainLayout.getChildren().addAll(file1Row, file2Row, file3Row);

        Scene scene = new Scene(mainLayout, 500, 300);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox createDownloadRow(String fileName) {
        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);

        Label lblName = new Label(fileName);
        lblName.setPrefWidth(90);

        ProgressBar progressBar = new ProgressBar(0.0);
        progressBar.setPrefWidth(200);

        Label lblPercentage = new Label("0%");
        lblPercentage.setPrefWidth(40);

        Button btnStart = new Button("Download");

        btnStart.setOnAction(e -> {
            btnStart.setDisable(true);
            startDownloadTask(progressBar, lblPercentage, btnStart);
        });

        row.getChildren().addAll(lblName, progressBar, lblPercentage, btnStart);
        return row;
    }

    private void startDownloadTask(ProgressBar progressBar, Label lblPercentage, Button btnStart) {
        Task<Void> downloadTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                int maxSteps = 100;
                for (int i = 0; i <= maxSteps; i++) {
                    if (isCancelled()) {
                        break;
                    }
                    updateProgress(i, maxSteps);
                    Thread.sleep((long) (Math.random() * 50 + 30));
                }
                return null;
            }
        };

        progressBar.progressProperty().bind(downloadTask.progressProperty());

        downloadTask.progressProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && newValue.doubleValue() >= 0) {
                lblPercentage.setText((int) (newValue.doubleValue() * 100) + "%");
            }
        });

        downloadTask.setOnSucceeded(e -> {
            progressBar.progressProperty().unbind();
            btnStart.setText("Done");
            btnStart.setDisable(true);
        });

        Thread thread = new Thread(downloadTask);
        thread.setDaemon(true);
        thread.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}