package com.example.morpion.Controller;

import com.example.morpion.MainMorpion;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javafx.scene.control.Button;
import javafx.util.Duration;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


public class JeuController {

    @FXML
    private Button bouton00;

    @FXML
    private Button bouton01;

    @FXML
    private Button bouton02;

    @FXML
    private Button bouton10;

    @FXML
    private Button bouton11;

    @FXML
    private Button bouton12;

    @FXML
    private Button bouton20;

    @FXML
    private Button bouton21;

    @FXML
    private Button bouton22;

    @FXML
    private Label labelGameJoueur1;

    @FXML
    private Label labelGameJoueur2;

    @FXML
    private Label labelTour;

    private Button[][] grille;

    private int ScoreJoueur1 = 0;

    private int ScoreJoueur2 = 0;

    private String message = "";

    private String triogagnant = "";

    private Stage stagePartie;

    // Symbole du joueur courant ('X' ou 'O')
    private char currentSymbol;

    // Indique si on est en mode contre l'IA
    private boolean modeOrdinateur;

    // Niveau de l'IA (1=aléatoire, 2=intelligent)
    private int niveauIA;

    // Indique qu’une partie est terminée
    private boolean isVictory;

    private char nextRoundStarter = 'X';

    // Images des symboles des joueurs
    private Image player1Image;
    private Image player2Image;

    @FXML
    private ImageView imageViewJoueur1;
    @FXML
    private ImageView imageViewJoueur2;

    @FXML
    private Label labelScoreJoueur1;

    @FXML
    private Label labelScoreJoueur2;

    @FXML
    private VBox vboxGroupPlayer1;

    @FXML
    private VBox vboxGroupPlayer2;

    public void setStageGame(Stage stage) {
        this.stagePartie = stage;
    }


    // Initialise la grille et les images des joueurs
    @FXML
    public void initialize() {
        grille = new Button[][]{{bouton00, bouton01, bouton02}, {bouton10, bouton11, bouton12}, {bouton20, bouton21, bouton22}};

        // Initialiser les boutons avec une taille fixe
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Définir une taille fixe pour chaque bouton
                grille[i][j].setMinSize(80, 80);
                grille[i][j].setPrefSize(80, 80);
                grille[i][j].setMaxSize(80, 80);
            }
        }
        setPlayerImages();


    }

    // Définit les images des joueurs
    void setPlayerImages() {

        // Mettre à jour les ImageView dès que les images sont définies
        imageViewJoueur1.setImage(player1Image);
        imageViewJoueur2.setImage(player2Image);

    }

    // Définit les noms des joueurs
    public void setNamePlayers(String nomJ1, String nomJ2) {
        labelGameJoueur1.setText("Joueur 1 : " + nomJ1);
        labelGameJoueur2.setText("Joueur 2 : " + nomJ2);
    }

    // Définit les scores des joueurs
    public void setScores(int score1, int score2) {
        this.ScoreJoueur1 = score1;
        this.ScoreJoueur2 = score2;
        labelScoreJoueur1.setText(String.valueOf(score1));
        labelScoreJoueur2.setText(String.valueOf(score2));
    }

    public int getLevelIA() {
        return this.niveauIA;
    }

    // Définit le mode ordinateur et son niveau
    public void setModeIA(boolean modeOrdinateur, int niveau) {
        this.modeOrdinateur = modeOrdinateur;
        this.niveauIA = niveau;
    }

    // Méthode pour définir les images des joueurs
    public void setPlayerImages(Image player1Image, Image player2Image) {
        this.player1Image = player1Image;
        this.player2Image = player2Image;

        // Mettre à jour les affichages immédiatement
        if (imageViewJoueur1 != null && imageViewJoueur2 != null) {
            imageViewJoueur1.setImage(player1Image);
            imageViewJoueur2.setImage(player2Image);
        }
    }

    // Méthode pour que l'ordinateur joue son coup
    // Fait jouer l'ordinateur de façon aléatoire
    // Choisit une case vide au hasard et y place son symbole
    private void playIAMoveRandom() {
        List<Button> libres = new ArrayList<>();
        for (Button[] ligne : grille)
            for (Button c : ligne)
                if (c.getText().isEmpty()) libres.add(c);
        if (libres.isEmpty()) return;
        Button choix = libres.get((int) (Math.random() * libres.size()));
        processMove(choix);
    }


    // Fait jouer l'ordinateur de façon intelligente
    // Essaie de gagner ou de bloquer l'adversaire
    private void playIAMoveSmart() {
        int niveauActuel = this.niveauIA;

        // Essayer de gagner
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j].getText().isEmpty()) {
                    // Test seulement le texte sans affecter l'apparence
                    grille[i][j].setText("O");
                    if (checkVictory("O")) {
                        // Si c'est une victoire, on joue réellement le coup via processMove
                        grille[i][j].setText(""); // On efface le test
                        processMove(grille[i][j]); // Joue le coup correctement avec image
                        return;
                    }
                    grille[i][j].setText("");
                }
            }
        }

        // Bloquer le coup gagnant de l'adversaire
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j].getText().isEmpty()) {
                    // Test seulement le texte sans affecter l'apparence
                    grille[i][j].setText("X");
                    if (checkVictory("X")) {
                        grille[i][j].setText("");
                        processMove(grille[i][j]);
                        return;
                    }
                    grille[i][j].setText("");
                }
            }
        }

        // Prendre le centre si disponible
        if (grille[1][1].getText().isEmpty()) {
            processMove(grille[1][1]);
            return;
        }

        // Prendre les coins
        List<Button> corners = Arrays.asList(grille[0][0], grille[0][2], grille[2][0], grille[2][2]);
        for (Button corner : corners) {
            if (corner.getText().isEmpty()) {
                processMove(corner);
                return;
            }
        }

        this.niveauIA = niveauActuel;

        // Si aucun coup stratégique, jouer aléatoirement
        playIAMoveRandom();
    }


    //Sélectionne la stratégie de l'ordinateur selon le niveau
    //Niveau 1: stratégie aléatoire
    //Niveau 2: stratégie intelligent
    private void playIAMove() {
        if (niveauIA == 1) {
            playIAMoveRandom();
        } else {
            playIAMoveSmart();
        }
    }

    // Démarre une nouvelle manche
    public void startRound(String starter) {

        isVictory = false;
        triogagnant = "";
        // Détermine le symbole de départ
        currentSymbol = starter.equals("Joueur 1") ? 'X' : 'O';
        updateLabelRound();

        // Si l'ordinateur commence, on lui laisse jouer après 0.5s
        if (modeOrdinateur && currentSymbol == 'O') {
            PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
            pause.setOnFinished(e -> playIAMove());
            pause.play();
        }
        nextRoundStarter = (currentSymbol == 'X' ? 'O' : 'X');
    }

    // Met à jour le label du tour
    private void updateLabelRound() {
        if (currentSymbol == 'X') {
            labelTour.setText("Tour de : " + labelGameJoueur1.getText().split(" : ")[1]);
            vboxGroupPlayer1.setStyle("-fx-background-color: #5B0E0E ;-fx-background-radius: 5px;  -fx-padding: 5px;");
        } else {
            labelTour.setText("Tour de : " + labelGameJoueur2.getText().split(" : ")[1]);
            vboxGroupPlayer2.setStyle("-fx-background-color: #5B0E0E;-fx-background-radius: 5px;  -fx-padding: 5px;");
        }
    }


    // Gère le clic sur un bouton
    @FXML
    public void clickButton(ActionEvent actionEvent) {
        if (isVictory) return;

        // Empêche de jouer si c'est l'IA qui doit jouer
        if (modeOrdinateur && currentSymbol == 'O') return;

        processMove((Button) actionEvent.getSource());
    }

    // Traite un coup
    private void processMove(Button b) {

        vboxGroupPlayer1.setStyle("-fx-background-color:  transparent;");
        vboxGroupPlayer2.setStyle("-fx-background-color:  transparent;");


        int niveauActuel = this.niveauIA;

        if (!b.getText().isEmpty() || isVictory) return;

        // Place l'image du joueur courant au lieu du texte
        Image currentImage = (currentSymbol == 'X') ? player1Image : player2Image;
        ImageView imageView = new ImageView(currentImage);

        // Réduire la taille des images
        imageView.setFitHeight(35);
        imageView.setFitWidth(35);

        // Préserver les proportions et centrer l'image
        imageView.setPreserveRatio(true);

        // Configurer le bouton pour ne pas changer de taille
        b.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        b.setMinSize(b.getPrefWidth(), b.getPrefHeight());

        b.setGraphic(imageView);
        b.setText(String.valueOf(currentSymbol)); // garde le texte mais invisible pour la logique
        b.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);

        // Vérifie victoire ou égalité
        if (checkVictory(String.valueOf(currentSymbol))) {
            isVictory = true;
            if (currentSymbol == 'X') ScoreJoueur1++;
            else ScoreJoueur2++;
            message = "Victoire du joueur : " + (currentSymbol == 'X' ? labelGameJoueur1.getText().split(" : ")[1] : labelGameJoueur2.getText().split(" : ")[1]);
            try {
                endGame();
            } catch (IOException ignored) {
            }
            return;
        }
        if (checkEquality()) {
            isVictory = true;
            message = "Match nul.";
            try {
                endGame();
            } catch (IOException ignored) {
            }
            return;
        }

        this.niveauIA = niveauActuel;

        // Bascule de symbole et met à jour le label du tour
        currentSymbol = (currentSymbol == 'X') ? 'O' : 'X';
        updateLabelRound();

        // Si c'est à l'ordinateur, il joue après 0.5s
        if (modeOrdinateur && currentSymbol == 'O') {
            PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
            pause.setOnFinished(e -> playIAMove());
            pause.play();
        }
    }

    // Vérifie une égalité
    public boolean checkEquality() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grille[i][j].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return !isVictory;
    }

    // Vérifie une victoire
    public boolean checkVictory(String symbole) {
        // Vérifie lignes
        triogagnant = "";
        for (int i = 0; i < 3; i++) {
            if (grille[i][0].getText().equals(symbole) && grille[i][1].getText().equals(symbole) && grille[i][2].getText().equals(symbole)) {
                triogagnant = "Ligne" + i;
                System.out.print(triogagnant);
                return true;
            }
        }

        // Vérifie colonnes
        for (int j = 0; j < 3; j++) {
            if (grille[0][j].getText().equals(symbole) && grille[1][j].getText().equals(symbole) && grille[2][j].getText().equals(symbole)) {
                triogagnant = "Colonne" + j;
                return true;
            }
        }

        // Diagonale 1
        if (grille[0][0].getText().equals(symbole) && grille[1][1].getText().equals(symbole) && grille[2][2].getText().equals(symbole)) {
            triogagnant = "Diagonale1";
            return true;
        }

        // Diagonale 2
        if (grille[0][2].getText().equals(symbole) && grille[1][1].getText().equals(symbole) && grille[2][0].getText().equals(symbole)) {
            triogagnant = "Diagonale2";
            return true;
        }
        return false;
    }

    // Gère la fin de partie
    public void endGame() throws IOException {
        isVictory = !checkEquality();

        if (!checkEquality()) {
            animWinningTrio(triogagnant);
        }

        // Attendre 2 secondes pour que l'animation soit visible
        PauseTransition pause = new PauseTransition(Duration.seconds(2));

        pause.setOnFinished(event -> {
            Platform.runLater(() -> {
                try {
                    // Charger la scène de fin de jeu après la pause
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/finjeu.fxml"));
                    Parent root = loader.load();

                    // Récupérer le contrôleur de la fin de jeu et lui transmettre les données
                    FinJeuController controller = loader.getController();
                    controller.setStageGame(stagePartie);
                    controller.setMessage(message);
                    controller.setScores(ScoreJoueur1, ScoreJoueur2, labelGameJoueur1.getText().split(" : ")[1], labelGameJoueur2.getText().split(" : ")[1]);
                    controller.setLevelIA(this.niveauIA);
                    controller.setPlayerImages(player1Image, player2Image);

                    // Créer et afficher la fenêtre modale après l'animation
                    Stage modalDialog = new Stage();
                    modalDialog.initModality(Modality.APPLICATION_MODAL);
                    modalDialog.setTitle("Morpion - Fin de Partie");
                    modalDialog.setScene(new Scene(root));
                    Image icon = new Image(Objects.requireNonNull(MainMorpion.class.getResourceAsStream("/image/logo.png")));
                    modalDialog.getIcons().add(icon);
                    modalDialog.showAndWait();  // Attendre que l'utilisateur ferme la fenêtre modale

                    // Réinitialiser la grille après la fin de la partie
                    resetGame();

                    isVictory = false;
                    String starterStr = (nextRoundStarter == 'X' ? "Joueur 1" : "Ordinateur");
                    startRound(starterStr);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
        });

        // Lancer la pause
        pause.play();
    }

    // Réinitialise la grille
    public void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grille[i][j].setText("");
                grille[i][j].setGraphic(null);
            }
        }
        triogagnant = "";
    }

    // Anime le trio gagnant
    public void animWinningTrio(String triogagnant) {
        Button[] boutons = new Button[3];

        // Déterminer quels boutons animer selon le trio gagnant
        switch (triogagnant) {
            case "Ligne0":
                boutons = new Button[]{bouton00, bouton01, bouton02};
                break;
            case "Ligne1":
                boutons = new Button[]{bouton10, bouton11, bouton12};
                break;
            case "Ligne2":
                boutons = new Button[]{bouton20, bouton21, bouton22};
                break;
            case "Colonne0":
                boutons = new Button[]{bouton00, bouton10, bouton20};
                break;
            case "Colonne1":
                boutons = new Button[]{bouton01, bouton11, bouton21};
                break;
            case "Colonne2":
                boutons = new Button[]{bouton02, bouton12, bouton22};
                break;
            case "Diagonale1":
                boutons = new Button[]{bouton00, bouton11, bouton22};
                break;
            case "Diagonale2":
                boutons = new Button[]{bouton02, bouton11, bouton20};
                break;
            default:
                return; // Si aucun trio gagnant n'est reconnu
        }

        // Animation avec clignotement et changement de couleur
        Timeline timeline = new Timeline();

        // 4 cycles de clignotement
        for (int i = 0; i < 4; i++) {
            // Couleur 1 (rouge vif)
            Button[] finalBoutons = boutons;
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(i * 0.5), e -> {
                for (Button bouton : finalBoutons) {
                    bouton.setStyle("-fx-background-color: #E63946; -fx-text-fill: white; -fx-border-color: #E63946; -fx-border-width: 2px;");
                    bouton.setScaleX(1.1);
                    bouton.setScaleY(1.1);
                }
            }));

            // Couleur 2 (retour à la normale)
            Button[] finalBoutons1 = boutons;
            timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(i * 0.5 + 0.25), e -> {
                for (Button bouton : finalBoutons1) {
                    bouton.setStyle("-fx-background-color: #5B0E0E; -fx-text-fill: #F1FAEE; -fx-border-color: #E63946; -fx-border-width: 2px;");
                    bouton.setScaleX(1.0);
                    bouton.setScaleY(1.0);
                }
            }));
        }

        // Réinitialiser le style à la fin de l'animation
        Button[] finalBoutons2 = boutons;
        timeline.setOnFinished(event -> {
            for (Button bouton : finalBoutons2) {
                bouton.setStyle("-fx-background-color: #5B0E0E; -fx-border-color: #E63946; -fx-border-width: 2px; -fx-text-fill: #F1FAEE;");
                bouton.setScaleX(1.0);
                bouton.setScaleY(1.0);
            }
        });

        timeline.play();
    }

    // Affiche les règles
    public void rulesGame(ActionEvent actionEvent) throws IOException {
        // Charger la vue des règles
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

    // Quitte le jeu
    public void leaveGame(ActionEvent actionEvent) {
        Platform.exit();
    }

    // Retourne au menu principal
    public void mainMenu(ActionEvent actionEvent) throws IOException {
        // Charger le menu principal
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/morpion/menu.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle fenêtre pour le menu
        Stage menuStage = new Stage();
        menuStage.setTitle("Morpion - Menu Principal");
        menuStage.setScene(new Scene(root));

        // Fermer la fenêtre de jeu actuelle
        if (stagePartie != null) {
            stagePartie.close();
        }

        // Afficher le menu
        menuStage.show();
    }
}




