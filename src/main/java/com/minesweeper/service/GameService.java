package com.minesweeper.service;

import com.minesweeper.domain.GameState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    @Autowired
    private MineFieldService mineFieldService;

    @Autowired
    private GameProcessorService gameProcessorService;

    public GameState initializeGame(int size, int mineCount) {
        GameState gameState = new GameState(size, mineCount);
        int[][] mineField = mineFieldService.generateMineField(size, mineCount);
        gameState.setMineField(mineField);
        return gameState;
    }

    public GameState makeMove(int x, int y, GameState gameState) {
//        if (gameState.isGameOver() || gameState.isGameWon()) {
//            return gameState;
//        }

        GameState updatedState = gameProcessorService.processMove(x, y, gameState);

        if (!updatedState.isGameOver() && gameProcessorService.checkWin(updatedState)) {
            updatedState.setGameWon(true);
        }

        return updatedState;
    }

    public void displayGame(GameState gameState) {
        String[][] userView = gameState.getUserView();
        int size = userView.length;

        System.out.print("  ");
        for (int i = 0; i < size; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        for (int i = 0; i < size; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < size; j++) {
                System.out.print(userView[i][j] + " ");
            }
            System.out.println();
        }
    }
}