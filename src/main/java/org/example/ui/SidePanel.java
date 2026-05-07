package org.example.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.game.GameState;

public class SidePanel extends VBox {

    private final Label scoreLabel;
    private final Label levelLabel;
    private final Label linesLabel;

    public SidePanel() {
        // Style de la boîte (Fond verdâtre façon vieil écran LCD)
        this.setStyle("-fx-background-color: #9ead86; -fx-border-color: #000000; -fx-border-width: 2px;");
        this.setPadding(new Insets(20));
        this.setSpacing(20);
        this.setAlignment(Pos.TOP_CENTER);
        this.setPrefWidth(150);

        // Création des textes
        scoreLabel = createLcdLabel("SCORE\n0");
        levelLabel = createLcdLabel("NIVEAU\n1");
        linesLabel = createLcdLabel("LIGNES\n0");

        // TODO: On ajoutera un petit Canvas ici plus tard pour dessiner la "Prochaine Pièce"

        this.getChildren().addAll(scoreLabel, levelLabel, linesLabel);
    }

    private Label createLcdLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Monospaced", FontWeight.BOLD, 18));
        label.setTextFill(Color.BLACK);
        label.setAlignment(Pos.CENTER);
        return label;
    }

    // Méthode appelée par la boucle de jeu pour rafraîchir les chiffres
    public void update(GameState state) {
        scoreLabel.setText("SCORE\n" + state.getScore());
        levelLabel.setText("NIVEAU\n" + state.getLevel());
        linesLabel.setText("LIGNES\n" + state.getLines());
    }
}