package com.example.segurplus1.model;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/segurplus1/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("SegurPlus");
        stage.setScene(scene);
        stage.show();
    }
}
