package org.example.game;

public class GameState {
    private int score = 0;
    private int lines = 0;
    private int level = 0;
    private boolean isGameOver = false;

 public void addLines(int cleared){
     if (cleared==0) return;
     lines += cleared;

     switch (cleared) {
         case 1 -> score += 100 * level;
         case 2 -> score += 300 * level;
         case 3 -> score += 500 * level;
         case 4 -> score += 800 * level;
     }
     level = 1 + lines /10;
 }
    public int getScore(){return score;}
    public int getLevel(){return level;}
    public int getLines(){return lines;}

    public boolean isGameOver() {
        return isGameOver;
    }

    public void setGameOver(boolean gameOver) {
        isGameOver = gameOver;
    }
}
