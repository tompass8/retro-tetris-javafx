# 🧱 Retro Tetris - JavaFX

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-17%2B-blue?style=for-the-badge)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

Un clone complet du célèbre jeu Tetris, développé en **Java** avec **JavaFX**.
Ce projet intègre une interface graphique stylisée imitant une console rétro (façon "Brick Game" / GameBoy), des effets sonores, et respecte une architecture **MVC (Modèle-Vue-Contrôleur)** stricte.

## ✨ Fonctionnalités

* **Gameplay Classique :** Chute des blocs, collisions, rotation des pièces, et complétion des lignes.
* **Hard Drop :** Possibilité de faire chuter la pièce instantanément au fond de la grille.
* **Système de Progression :** * Le score augmente en fonction du nombre de lignes détruites d'un coup (combo).
    * Le niveau augmente toutes les 10 lignes, accélérant la vitesse de chute des blocs.
* **Design "Console Rétro" :** Interface graphique personnalisée avec écran style LCD et habillage de console portable.
* **Audio :** * Musique de fond (générée aléatoirement via un système de playlist).
    * Effets sonores lors de la complétion d'une ligne et lors du Game Over.
* **Replayabilité :** Écran de Game Over interactif permettant de relancer une partie sans quitter l'application.

## 🏗️ Architecture Technique (MVC)

Le code est structuré de manière à séparer la logique métier de l'affichage :
* `model/` : Contient les données pures (Les matrices 2D des Tetrominos et la fabrique de pièces).
* `game/` : Contient le moteur du jeu (La grille `Board`, la détection des collisions, et l'état de la partie `GameState`).
* `ui/` : Contient l'affichage JavaFX (`GameRenderer` pour dessiner sur le Canvas, et `SidePanel` pour l'écran LCD).

## 🎮 Contrôles du jeu

| Touche | Action |
| :--- | :--- |
| **Flèche Gauche** | Déplacer à gauche |
| **Flèche Droite** | Déplacer à droite |
| **Flèche Bas** | Accélérer la chute |
| **Flèche Haut** | Pivoter la pièce |
| **Espace** | "Hard Drop" (Chute instantanée) |
| **R** | Rejouer (À l'écran Game Over) |

## 🚀 Installation et Lancement

**Prérequis :** Avoir Java 17 (ou supérieur) et Maven installés sur votre machine.

1. Clonez ce dépôt :
   ```bash
   git clone [https://github.com/tompass8/retro-tetris-javafx.git](https://github.com/tompass8/retro-tetris-javafx.git)
   Placez-vous dans le dossier du projet :


2.  ````bash
    cd retro-tetris-javafx
3.Compilez et lancez le jeu via le plugin Maven JavaFX :

````Bash
mvn clean javafx:run