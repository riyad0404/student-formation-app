package com.example.sfapp;

import com.example.sfapp.db.Database;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Database.init();
        FXMLLoader fxml = new FXMLLoader(getClass().getResource("/views/main_view.fxml"));
        Scene scene = new Scene(fxml.load(), 650, 420);
        stage.setTitle("Students & Formations");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}