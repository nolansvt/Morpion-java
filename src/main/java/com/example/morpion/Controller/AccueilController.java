package com.example.morpion.Controller;

import com.example.morpion.MainMorpion;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;


public class AccueilController {

    @FXML
    private Button boutonJouer;
    @FXML
    private VBox accueilRoot;


    @FXML
    public void initialize() {
        // Récupère l'URL de la ressource dans le JAR
        String imageBackground = Objects.requireNonNull(getClass().getResource("/image/background_menu.png")).toExternalForm();

        // Applique le style de fond
        accueilRoot.setStyle("-fx-background-image: url('" + imageBackground + "');" + "-fx-background-size: cover;" + "-fx-background-repeat: no-repeat;");
    }


    // Affiche la fenêtre des règles du jeu
    @FXML
    void displayRules(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/rules.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle fenêtre modale pour les règles
        Stage rulesStage = new Stage();
        rulesStage.initModality(Modality.APPLICATION_MODAL);
        rulesStage.setTitle("Morpion - Règles du jeu");
        rulesStage.setScene(new Scene(root));
        Image icon = new Image(Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png")));
        rulesStage.getIcons().add(icon);
        rulesStage.show();
    }

    // Démarre le jeu en ouvrant le menu de configuration
    @FXML
    void playGame(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/menu.fxml"));
        Parent root = loader.load();

        Stage stage = new Stage();
        stage.setTitle("Morpion - Menu Principal");
        stage.setScene(new Scene(root));

        // Fermer la fenêtre d'accueil
        Stage stage1 = (Stage) boutonJouer.getScene().getWindow();
        stage1.close();

        // Ajouter l'icône et afficher la fenêtre de paramètres
        Image icon = new Image((Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png"))));
        stage.getIcons().add(icon);
        stage.show();
    }

    // Quitte l'application
    @FXML
    void leaveGame(ActionEvent event) {
        Platform.exit();
    }
}

