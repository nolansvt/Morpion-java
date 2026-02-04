package com.example.morpion.Controller;

import com.example.morpion.MainMorpion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.stage.Window;


import java.io.File;
import java.io.IOException;
import java.util.Objects;


public class MenuController {


    @FXML
    private ToggleGroup groupeJoueur;

    @FXML
    private HBox hboxJoueur2;

    @FXML
    private VBox hboxNiveau;

    @FXML
    private Label labelMenuErreur;

    @FXML
    private TextField nomjoueur1;

    @FXML
    private TextField nomjoueur2;

    @FXML
    private RadioButton radioJ1Ordi;

    @FXML
    private RadioButton radioNiveau1;

    @FXML
    private RadioButton radioNiveau2;

    @FXML
    private RadioButton radioj2;

    @FXML
    private ImageView imgPlayer1;

    @FXML
    private ImageView imgPlayer2;

    // Adapte l'interface selon le mode de jeu choisi
    // En mode un joueur contre l'ordinateur, active les options de niveau et désactive la saisie du nom du joueur 2
    // En mode deux joueurs, désactive les options de niveau et active la saisie du nom du joueur 2
    public void adaptSection(boolean unJoueur) {
        if (unJoueur) {
            radioj2.setText("Ordinateur");
            hboxNiveau.setDisable(false);
            hboxJoueur2.setDisable(true);
            nomjoueur2.setText("Ordinateur");

        } else {
            radioj2.setText("Joueur 2");
            hboxNiveau.setDisable(true);
            hboxJoueur2.setDisable(false);
            nomjoueur2.setText("");
        }
    }

    // Gère le changement de mode de jeu
    // Met à jour l'interface en fonction du mode sélectionné
    @FXML
    private void modeChange() {
        boolean unJoueur = radioJ1Ordi.isSelected();
        adaptSection(unJoueur);
    }

    // Lance la partie
    // Vérifie que toutes les informations nécessaires sont renseignées, puis démarre le jeu
    public void launchGame(javafx.event.ActionEvent actionEvent) throws IOException, InterruptedException {
        // Réinitialiser le message d'erreur
        labelMenuErreur.setText("");

        // Vérifier que le niveau de l'ordinateur est choisi en mode 1 joueur
        if (radioJ1Ordi.isSelected()) {
            if (!radioNiveau1.isSelected() & !radioNiveau2.isSelected()) {
                labelMenuErreur.setText("Veuillez choisir le niveau de l'ordinateur.");
                return;
            }
        }

        // Vérifier que les noms des joueurs sont renseignés
        if (nomjoueur1.getText().isEmpty() || nomjoueur2.getText().isEmpty()) {
            labelMenuErreur.setText("Veuillez renseigner les noms des deux joueurs avant de lancer la partie.");
            return;
        }

        // Vérifier que les noms des joueurs sont différents
        if (Objects.equals(nomjoueur1.getText(), nomjoueur2.getText())) {
            labelMenuErreur.setText("Les deux joueurs ne peuvent pas avoir le même nom. Veuillez entrer des noms différents.");
            return;
        }

        // Vérifier que les noms des joueurs ne sont pas trop longs
        if (nomjoueur1.getText().length() > 13 || nomjoueur2.getText().length() > 13) {
            labelMenuErreur.setText("Les noms des joueurs doivent contenir 12 caractères maximum.");
            return;
        }

        // Charger l'interface de jeu
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/jeu.fxml"));
        Parent root = loader.load();

        // Récupérer le contrôleur du jeu pour configurer la partie
        JeuController jeuController = loader.getController();

        // Transmettre les noms des joueurs
        String j1 = nomjoueur1.getText();
        String j2 = nomjoueur2.getText();
        jeuController.setNamePlayers(j1, j2);

        // Transmettre les images des joueurs
        Image symbolPlayer1 = imgPlayer1.getImage();
        Image symbolPlayer2 = imgPlayer2.getImage();
        jeuController.setPlayerImages(symbolPlayer1, symbolPlayer2);

        // Déterminer quel joueur commence
        RadioButton selectedRadioButton = (RadioButton) groupeJoueur.getSelectedToggle();
        String selectedTour = selectedRadioButton.getText();

        boolean modeOrdi = radioJ1Ordi.isSelected();
        int niveau = radioNiveau1.isSelected() ? 1 : 2;
        jeuController.setModeIA(modeOrdi, niveau);

        // Appeler la méthode setTour avec le texte du radio bouton
        String selected = selectedTour.equals("Joueur 1") ? "Joueur 1" : "Ordinateur";
        jeuController.startRound(selected);


        // Créer une nouvelle fenêtre
        Stage stage = new Stage();
        stage.setTitle("Morpion - Jeu");
        stage.setScene(new Scene(root));

        jeuController.setStageGame(stage);


        Stage stage1 = (Stage) nomjoueur1.getScene().getWindow();
        stage1.close();
        Image icon = new Image(Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png")));
        stage.getIcons().add(icon);
        stage.show();

    }

    // Permet de choisir une image
    @FXML
    private void onPickImage(ActionEvent evt) {
        // Récupérer la fenêtre par le bouton
        Button src = (Button) evt.getSource();
        Window window = src.getScene().getWindow();

        // Configurer et ouvrir le FileChooser
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choisissez une image de symbole");
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.gif"));
        File file = chooser.showOpenDialog(window);
        if (file == null) return;  // l'utilisateur a annulé

        // Charger l'image
        Image img = new Image(file.toURI().toString());

        // Mettre à jour l'ImageView correspondant
        switch (src.getId()) {
            case "btnPick1":
                imgPlayer1.setImage(img);
                break;
            case "btnPick2":
                imgPlayer2.setImage(img);
                break;
        }
    }
}


