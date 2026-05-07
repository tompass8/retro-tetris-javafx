package org.example.model;

import javafx.scene.paint.Color;

public class Tetromino {
    private int[][] matrix;
    private int x, y;
    private final Color color;

    public Tetromino(TetrominoShape shape) {
        this.matrix = shape.getShape();
        this.color = shape.getColor();
        this.x = 10 / 2 - this.matrix[0].length / 2;
        this.y = 0;
    }

    public int[][] getMatrix() { return matrix; }
    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public Color getColor() { return color; }

    public void rotate() {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] newMatrix = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                newMatrix[j][rows - 1 - i] = matrix[i][j];
            }
        }
        this.matrix = newMatrix;
    }

    public void undoRotate() {
        rotate(); rotate(); rotate();
    }
}