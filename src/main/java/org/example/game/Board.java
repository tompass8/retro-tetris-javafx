package org.example.game;

import javafx.scene.paint.Color;

public class Board {
    public static final int COLUMNS = 10;
    public static final int ROWS = 20;
    private final Color[][] grid;

    public Board() {
        grid = new Color[ROWS][COLUMNS];
    }

    public Color[][] getGrid() { return grid; }

    public boolean isCollision(int x, int y, int[][] matrix) {
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                if (matrix[r][c] != 0) {
                    int boardX = x + c;
                    int boardY = y + r;

                    // Vérifie les murs et le sol
                    if (boardX < 0 || boardX >= COLUMNS || boardY >= ROWS) {
                        return true;
                    }
                    // Vérifie les autres pièces (sauf si on est au-dessus du plafond)
                    if (boardY >= 0 && grid[boardY][boardX] != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void mergePiece(int x, int y, int[][] matrix, Color color) {
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[0].length; c++) {
                if (matrix[r][c] != 0 && y + r >= 0) {
                    grid[y + r][x + c] = color;
                }
            }
        }
    }

    public int clearFullLines() {
        int linesCleared = 0;
        for (int r = ROWS - 1; r >= 0; r--) {
            boolean full = true;
            for (int c = 0; c < COLUMNS; c++) {
                if (grid[r][c] == null) {
                    full = false;
                    break;
                }
            }

            if (full) {
                linesCleared++;
                // Décale tout vers le bas
                for (int y = r; y > 0; y--) {
                    System.arraycopy(grid[y - 1], 0, grid[y], 0, COLUMNS);
                }
                // Vide la ligne du haut
                for (int c = 0; c < COLUMNS; c++) {
                    grid[0][c] = null;
                }
                r++; // Revérifie la ligne actuelle au cas où
            }
        }
        return linesCleared;
    }
}