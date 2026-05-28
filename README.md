# Morpion - JavaFX

Jeu de morpion (Tic-Tac-Toe) en Java avec interface graphique JavaFX. Jouable en local à deux joueurs ou contre une IA avec deux niveaux de difficulté.

---

## Aperçu

![Écran d'accueil](screenshots/page_accueil.png)

![Plateau de jeu](screenshots/page_jeu.png)

---

## Fonctionnalités

- **Mode 2 joueurs** - deux joueurs sur le même écran
- **Mode contre l'IA** - deux niveaux de difficulté :
  - **Niveau 1** - coups aléatoires
  - **Niveau 2** - IA intelligente (bloque les victoires adverses, vise le centre et les coins)
- **Symboles personnalisables** - chaque joueur peut importer son propre symbole (PNG, JPG, GIF)
- **Suivi des scores** - les scores s'accumulent sur plusieurs manches sans relancer le jeu
- **Choix du premier joueur** - sélectionnable avant le lancement de la partie
- **Animation de victoire** - clignotement de la combinaison gagnante
- **Règles intégrées** - fenêtre modale accessible depuis l'accueil et depuis le plateau
- **Noms des joueurs** - personnalisables (12 caractères max, doivent être différents)

---

## Stack technique

| Technologie | Version |
|---|---|
| Java | 24 |
| JavaFX | 17.0.6 |
| Maven | 3.x |
| JUnit Jupiter | 5.10.2 |

---

## Structure du projet

```
src/
└── main/
    ├── java/com/example/morpion/
    │   ├── MainMorpion.java              # Point d'entrée JavaFX
    │   └── Controller/
    │       ├── AccueilController.java    # Écran d'accueil
    │       ├── MenuController.java       # Configuration de la partie
    │       ├── JeuController.java        # Logique du plateau de jeu
    │       ├── FinJeuController.java     # Écran de fin de partie
    │       ├── RulesController.java      # Fenêtre des règles
    │       └── MainJar.java              # Launcher pour le JAR
    └── resources/com/example/morpion/
        ├── accueil.fxml
        ├── menu.fxml
        ├── jeu.fxml
        ├── finjeu.fxml
        ├── rules.fxml
        └── style.css
```

---

## Lancer le projet

### Prérequis

- Java 24+
- Maven 3.x

### Via Maven

```bash
mvn clean javafx:run
```

### Via le JAR précompilé

```bash
java -jar out/artifacts/Morpion_jar/Morpion.jar
```

---

## Navigation dans l'application

```
Accueil
  ├── Règles du jeu  (fenêtre modale)
  ├── Jouer  ->  Menu de configuration
  │               └── Lancer la partie  ->  Plateau de jeu
  │                                           ├── Règles  (fenêtre modale)
  │                                           ├── Menu principal
  │                                           ├── Quitter
  │                                           └── Fin de partie  (fenêtre modale)
  │                                                   ├── Rejouer
  │                                                   ├── Changer de joueurs  ->  Menu
  │                                                   └── Quitter
  └── Quitter
```

---

## Logique de l'IA (Niveau 2)

L'IA suit la priorité suivante à chaque coup :

1. Jouer le coup gagnant si disponible
2. Bloquer le coup gagnant de l'adversaire
3. Prendre la case centrale
4. Prendre un coin libre
5. Coup aléatoire en dernier recours

---

## Auteur

[nolansvt](https://github.com/nolansvt)
