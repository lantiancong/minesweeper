package com.minesweeper.service;

import com.minesweeper.domain.GameState;
import com.minesweeper.domain.Position;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.Queue;

@Service
public class GameProcessorService {

    public GameState processMove(int x, int y, GameState gameState) {
        String[][] userView = gameState.getUserView();
        int[][] mineField = gameState.getMineField();

        if (mineField[x][y] == -1) {
            userView[x][y] = "-1";
            gameState.setGameOver(true);
            return revealAllMines(gameState);
        }

        if (mineField[x][y] > 0) {
            userView[x][y] = String.valueOf(mineField[x][y]);
        } else if (mineField[x][y] == 0) {
            bfsReveal(x, y, userView, mineField);
        }

        gameState.setUserView(userView);
        return gameState;
    }

    private void bfsReveal(int startX, int startY, String[][] userView, int[][] mineField) {
        int size = userView.length;
        boolean[][] visited = new boolean[size][size];
        Queue<Position> queue = new LinkedList<>();
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        queue.offer(new Position(startX, startY));
        visited[startX][startY] = true;

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            int x = current.getX();
            int y = current.getY();

            userView[x][y] = String.valueOf(mineField[x][y]);

            if (mineField[x][y] > 0) continue;

            for (int i = 0; i < 8; i++) {
                int nx = x + dx[i];
                int ny = y + dy[i];

                if (nx >= 0 && nx < size && ny >= 0 && ny < size && !visited[nx][ny] && mineField[nx][ny] != -1) {
                    queue.offer(new Position(nx, ny));
                    visited[nx][ny] = true;
                }
            }
        }
    }

    public boolean checkWin(GameState gameState) {
        String[][] userView = gameState.getUserView();
        int[][] mineField = gameState.getMineField();
        int size = userView.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (mineField[i][j] != -1 && "*".equals(userView[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    public GameState revealAllMines(GameState gameState) {
        String[][] userView = gameState.getUserView();
        int[][] mineField = gameState.getMineField();
        int size = userView.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (mineField[i][j] == -1) {
                    userView[i][j] = "X";
                }
            }
        }

        gameState.setUserView(userView);
        return gameState;
    }
}