package com.example.morpion;

import com.example.morpion.Controller.MenuController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class MainMorpion extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // Charge et affiche la fenêtre principale
        FXMLLoader fxmlLoader = new FXMLLoader(MainMorpion.class.getResource("accueil.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 300, 350);
        stage.setTitle("Morpion - Accueil");
        stage.setScene(scene);

        Image icon = new Image(Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png")));
        stage.getIcons().add(icon);
        scene.getStylesheets().add(Objects.requireNonNull(MenuController.class.getResource("/com/example/morpion/style.css")).toString());

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
