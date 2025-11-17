package org.server.resumenlpmatcher;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ResumeNLPMatcherApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(ResumeNLPMatcherApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("styles.css")).toExternalForm());

        stage.setTitle("Resume NLP Matcher");
        stage.setScene(scene);

        stage.setMinWidth(720);
        stage.setMinHeight(480);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}