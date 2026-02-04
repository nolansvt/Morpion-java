package com.example.morpion.Controller;


import com.example.morpion.MainMorpion;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class FinJeuController {


    @FXML
    private TableView<ObservableList<String>> tableScores;

    @FXML
    private TableColumn<ObservableList<String>, String> colJoueur1;

    @FXML
    private TableColumn<ObservableList<String>, String> colJoueur2;

    @FXML
    private Label messageFin;

    private Stage stagePartie;
    private int niveauIA;
    private Image player1Image;
    private Image player2Image;


    // Définit le niveau de l'IA
    public void setLevelIA(int niveau) {
        this.niveauIA = niveau;
    }

    // Définit les images des joueurs
    public void setPlayerImages(Image player1Image, Image player2Image) {
        this.player1Image = player1Image;
        this.player2Image = player2Image;
    }

    // Définit la fenêtre de la partie
    public void setStageGame(Stage stage) {
        this.stagePartie = stage;
    }

    // Ferme la fenêtre actuelle
    public void closeStage() {
        Stage stage = (Stage) messageFin.getScene().getWindow();
        stage.close();
    }

    // Met à jour les scores et les noms des joueurs dans le tableau
    public void setScores(int score1, int score2, String nom1, String nom2) {
        // Met les titres de colonnes
        System.out.println("setScores");
        colJoueur1.setText(nom1);
        colJoueur2.setText(nom2);

        colJoueur1.setSortable(false);
        colJoueur2.setSortable(false);

        tableScores.setFocusTraversable(false);
        tableScores.setMouseTransparent(true);

        // Indiquer quelles données afficher
        colJoueur1.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(0)));
        colJoueur2.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(1)));

        // Ajouter la ligne avec les scores
        ObservableList<String> ligne = FXCollections.observableArrayList(String.valueOf(score1), String.valueOf(score2));

        tableScores.getItems().clear();
        tableScores.getItems().add(ligne);
    }


    // Définit le message de fin de partie
    public void setMessage(String message) {
        System.out.println("setMessage");
        messageFin.setText(message);
    }

    // Quitte le jeu
    public void leaveGame(ActionEvent event) {
        closeStage();
        Platform.exit();
    }

    // Relance une nouvelle partie
    public void playAgain(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/jeu.fxml"));
        Parent root = loader.load();

        Stage gameStage = stagePartie;
        gameStage.setScene(new Scene(root));

        JeuController jeuController = loader.getController();
        jeuController.setStageGame(gameStage);
        jeuController.setNamePlayers(colJoueur1.getText(), colJoueur2.getText());

        int score1 = Integer.parseInt(tableScores.getItems().get(0).get(0));
        int score2 = Integer.parseInt(tableScores.getItems().get(0).get(1));
        jeuController.setScores(score1, score2);

        // Transmettre les images des joueurs à la nouvelle partie
        jeuController.setPlayerImages(player1Image, player2Image);


        // Si c'était une partie contre l'ordinateur
        if (colJoueur2.getText().equals("Ordinateur")) {
            // Récupérer le niveau du contrôleur précédent via le stage
            JeuController oldController = (JeuController) gameStage.getUserData();
            int niveau = (oldController != null) ? oldController.getLevelIA() : this.niveauIA;
            jeuController.setModeIA(true, niveau); // Ajout de cette ligne
            jeuController.startRound("Joueur 1");
        } else {
            // Mode 2 joueurs
            jeuController.setModeIA(false, 0);
            jeuController.startRound("Joueur 1");  // Toujours commencer par Joueur 1 en mode 2 joueurs
        }


        // Stocker le nouveau contrôleur pour la prochaine fois
        gameStage.setUserData(jeuController);

        closeStage();
    }

    // Change les joueurs et retourne au menu
    public void changePlayers(ActionEvent actionEvent) throws IOException {


        // Fermer la fenêtre de fin
        Stage stageFin = (Stage) messageFin.getScene().getWindow();
        stageFin.close();

        // Fermer la fenêtre de partie
        if (stagePartie != null) {
            stagePartie.close();
        }

        // Ouvrir Menu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/menu.fxml"));
        Parent root = loader.load();

        Stage menuStage = new Stage();
        menuStage.setTitle("Morpion - Menu Principal");
        menuStage.setScene(new Scene(root));
        Image icon = new Image(Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png")));
        menuStage.getIcons().add(icon);
        menuStage.show();
    }
}
