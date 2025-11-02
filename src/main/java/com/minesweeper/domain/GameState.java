package com.minesweeper.domain;

public class GameState {
    private String[][] userView;
    private int[][] mineField;
    private boolean gameOver;
    private boolean gameWon;
    private int size;
    private int mineCount;

    public GameState() {}

    public GameState(int size, int mineCount) {
        this.size = size;
        this.mineCount = mineCount;
        this.userView = new String[size][size];
        this.gameOver = false;
        this.gameWon = false;
        initializeUserView();
    }

    private void initializeUserView() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                userView[i][j] = "*";
            }
        }
    }

    // getters and setters
    public String[][] getUserView() { return userView; }
    public void setUserView(String[][] userView) { this.userView = userView; }
    public int[][] getMineField() { return mineField; }
    public void setMineField(int[][] mineField) { this.mineField = mineField; }
    public boolean isGameOver() { return gameOver; }
    public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }
    public boolean isGameWon() { return gameWon; }
    public void setGameWon(boolean gameWon) { this.gameWon = gameWon; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
    public int getMineCount() { return mineCount; }
    public void setMineCount(int mineCount) { this.mineCount = mineCount; }
}