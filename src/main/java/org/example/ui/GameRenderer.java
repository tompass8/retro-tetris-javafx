package org.example.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.game.Board;
import org.example.model.Tetromino;

public class GameRenderer {
    public static final int TILE_SIZE = 30;

    public void draw(GraphicsContext gc, Board board, Tetromino piece, boolean isGameOver) {
        // Efface le canvas
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, Board.COLUMNS * TILE_SIZE, Board.ROWS * TILE_SIZE);

        // Dessine la grille figée
        Color[][] grid = board.getGrid();
        for (int r = 0; r < Board.ROWS; r++) {
            for (int c = 0; c < Board.COLUMNS; c++) {
                if (grid[r][c] != null) {
                    drawTile(gc, c, r, grid[r][c]);
                }
            }
        }

        // Dessine la pièce en cours de chute (seulement si on n'a pas perdu)
        if (piece != null && !isGameOver) {
            int[][] matrix = piece.getMatrix();
            for (int r = 0; r < matrix.length; r++) {
                for (int c = 0; c < matrix[0].length; c++) {
                    if (matrix[r][c] != 0) {
                        drawTile(gc, piece.getX() + c, piece.getY() + r, piece.getColor());
                    }
                }
            }
        }

        // Affiche l'écran GAME OVER
        if (isGameOver) {
            gc.setFill(new Color(0, 0, 0, 0.7)); // Filtre sombre
            gc.fillRect(0, 0, Board.COLUMNS * TILE_SIZE, Board.ROWS * TILE_SIZE);

            gc.setFill(Color.RED);
            gc.setFont(Font.font("Monospaced", FontWeight.BOLD, 40));
            gc.fillText("GAME OVER", 35, (Board.ROWS * TILE_SIZE) / 2.0);

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("Monospaced", FontWeight.NORMAL, 15));
            gc.fillText("Appuyez sur R pour rejouer", 30, (Board.ROWS * TILE_SIZE) / 2.0 + 40);
        }
    }

    private void drawTile(GraphicsContext gc, int x, int y, Color color) {
        gc.setFill(color);
        gc.fillRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
        gc.setStroke(Color.DARKGRAY);
        gc.strokeRect(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }
}