package org.example.model;
import java.util.Random;

public class TetrominoFactory {
    private static final Random random = new Random();

    public static Tetromino getRandomPiece() {
        TetrominoShape[] shapes = TetrominoShape.values();
        return new Tetromino(shapes[random.nextInt(shapes.length)]);
    }
}