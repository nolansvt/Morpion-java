package com.example.morpion.Controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;


public class RulesController {

    // Bouton pour fermer la fenêtre
    @FXML
    private Button btnFermer;

    // Ferme la fenêtre des règles
    @FXML
    public void leaveGame(ActionEvent actionEvent) {
        Stage stageFin = (Stage) btnFermer.getScene().getWindow();
        stageFin.close();
    }
}
