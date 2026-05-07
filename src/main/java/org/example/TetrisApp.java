package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import org.example.game.Board;
import org.example.game.GameState;
import org.example.model.Tetromino;
import org.example.model.TetrominoFactory;
import org.example.ui.GameRenderer;
import org.example.ui.SidePanel;

import java.net.URL;

public class TetrisApp extends Application {

    private Board board;
    private Tetromino currentPiece;
    private GameState state;
    private GameRenderer renderer;
    private SidePanel sidePanel;
    private GraphicsContext gc;
    private long lastUpdate = 0;
    private AnimationTimer gameLoop;

    // Déclaration des sons
    private MediaPlayer backgroundMusic;
    private AudioClip clearSound;
    private AudioClip gameOverSound;

    @Override
    public void start(Stage primaryStage) {
        // Initialisation de la fenêtre graphique
        Canvas canvas = new Canvas(Board.COLUMNS * GameRenderer.TILE_SIZE, Board.ROWS * GameRenderer.TILE_SIZE);
        gc = canvas.getGraphicsContext2D();

        sidePanel = new SidePanel();

        HBox screen = new HBox(canvas, sidePanel);
        screen.setStyle("-fx-border-color: black; -fx-border-width: 4px;");

        VBox console = new VBox(screen);
        console.setPadding(new Insets(30));
        console.setStyle("-fx-background-color: #f7d51d; -fx-background-radius: 15px; -fx-border-radius: 15px; -fx-border-color: #d1b00a; -fx-border-width: 3px;");
        console.setAlignment(Pos.CENTER);

        VBox root = new VBox(console);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #111111;");
        root.setPadding(new Insets(50));

        Scene scene = new Scene(root);

        // Gestion du clavier
        scene.setOnKeyPressed(e -> {
            if (state.isGameOver()) {
                // Si on a perdu, seule la touche R marche pour rejouer
                if (e.getCode() == javafx.scene.input.KeyCode.R) {
                    restartGame();
                }
                return;
            }

            switch (e.getCode()) {
                case LEFT -> { if (!board.isCollision(currentPiece.getX() - 1, currentPiece.getY(), currentPiece.getMatrix())) currentPiece.setX(currentPiece.getX() - 1); }
                case RIGHT -> { if (!board.isCollision(currentPiece.getX() + 1, currentPiece.getY(), currentPiece.getMatrix())) currentPiece.setX(currentPiece.getX() + 1); }
                case DOWN -> movePieceDown();
                case UP -> {
                    currentPiece.rotate();
                    if (board.isCollision(currentPiece.getX(), currentPiece.getY(), currentPiece.getMatrix())) currentPiece.undoRotate();
                }
                case SPACE -> {
                    // Hard Drop : on descend d'un coup
                    while (!board.isCollision(currentPiece.getX(), currentPiece.getY() + 1, currentPiece.getMatrix())) {
                        currentPiece.setY(currentPiece.getY() + 1);
                    }
                    movePieceDown();
                }
            }
            renderer.draw(gc, board, currentPiece, state.isGameOver());
        });

        primaryStage.setTitle("Retro Tetris");
        primaryStage.setScene(scene);
        primaryStage.show();

        initGame(); // Lance les variables de la première partie
        startGameLoop(); // Lance l'animation
    }

    private void initGame() {
        board = new Board();
        state = new GameState();
        renderer = new GameRenderer();
        sidePanel.update(state); // Remet le score à zéro
        currentPiece = TetrominoFactory.getRandomPiece();

        playRandomMusic(); // Lance la musique
    }

    private void restartGame() {
        if (backgroundMusic != null) {
            backgroundMusic.stop(); // Coupe la musique de Game Over ou précédente
        }
        initGame();
        startGameLoop();
    }

    private void playRandomMusic() {
        try {
            // Charge le bruitage d'une ligne réussie
            URL clearUrl = getClass().getResource("/succes.wav");
            if (clearUrl != null && clearSound == null) clearSound = new AudioClip(clearUrl.toExternalForm());

            URL overUrl = getClass().getResource("/gameover.wav");
            if (overUrl != null && gameOverSound == null) gameOverSound = new AudioClip(overUrl.toExternalForm());
            // PLAYLIST ALÉATOIRE : Tu peux ajouter d'autres musiques ici !
            String[] playlist = {"/tetris.wav.mp3"};
            int index = (int) (Math.random() * playlist.length);
            String track = playlist[index];

            URL musicUrl = getClass().getResource(track);
            if (musicUrl != null) {
                if (backgroundMusic != null) backgroundMusic.stop();
                Media media = new Media(musicUrl.toExternalForm());
                backgroundMusic = new MediaPlayer(media);
                backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE);
                backgroundMusic.play();
            }
        } catch (Exception e) {
            System.out.println("Erreur audio : " + e.getMessage());
        }
    }

    private void movePieceDown() {
        if (!board.isCollision(currentPiece.getX(), currentPiece.getY() + 1, currentPiece.getMatrix())) {
            currentPiece.setY(currentPiece.getY() + 1);
        } else {
            // Fige la pièce
            board.mergePiece(currentPiece.getX(), currentPiece.getY(), currentPiece.getMatrix(), currentPiece.getColor());

            // Lignes complètes ?
            int cleared = board.clearFullLines();
            if (cleared > 0) {
                state.addLines(cleared);
                if (clearSound != null) clearSound.play(); // Bruitage de réussite
            }

            sidePanel.update(state);
            currentPiece = TetrominoFactory.getRandomPiece();

            // Vérification Game Over
            if (board.isCollision(currentPiece.getX(), currentPiece.getY(), currentPiece.getMatrix())) {
                state.setGameOver(true);
                if (backgroundMusic != null) backgroundMusic.stop(); // Arrête la musique joyeuse
                if (gameOverSound != null) gameOverSound.play(); // Joue le son de défaite (si tu en mets un)
                renderer.draw(gc, board, currentPiece, state.isGameOver()); // Affiche GAME OVER immédiatement
            }
        }
    }

    private void startGameLoop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (state.isGameOver()) {
                    this.stop();
                    return;
                }
                long fallSpeedNs = (long) Math.max(100_000_000, 500_000_000 - (state.getLevel() - 1) * 40_000_000L);
                if (now - lastUpdate >= fallSpeedNs) {
                    movePieceDown();
                    lastUpdate = now;
                    renderer.draw(gc, board, currentPiece, state.isGameOver());
                }
            }
        };
        gameLoop.start();
    }
}