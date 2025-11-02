package com.minesweeper.service;

import com.minesweeper.domain.GameState;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class MineFieldService {
    private Random random = new Random();

    public int[][] generateMineField(int size, int mineCount) {
        int[][] mineField = new int[size][size];
        initializeMineField(mineField);
        placeMines(mineField, mineCount);
        calculateNumbers(mineField);
        return mineField;
    }

    private void initializeMineField(int[][] mineField) {
        for (int i = 0; i < mineField.length; i++) {
            for (int j = 0; j < mineField[i].length; j++) {
                mineField[i][j] = 0;
            }
        }
    }

    private void placeMines(int[][] mineField, int mineCount) {
        int minesPlaced = 0;
        int size = mineField.length;

        while (minesPlaced < mineCount) {
            int x = random.nextInt(size);
            int y = random.nextInt(size);

            if (mineField[x][y] != -1) {
                mineField[x][y] = -1;
                minesPlaced++;
            }
        }
    }

    private void calculateNumbers(int[][] mineField) {
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        int size = mineField.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (mineField[i][j] == -1) continue;

                int count = 0;
                for (int k = 0; k < 8; k++) {
                    int ni = i + dx[k];
                    int nj = j + dy[k];

                    if (ni >= 0 && ni < size && nj >= 0 && nj < size && mineField[ni][nj] == -1) {
                        count++;
                    }
                }
                mineField[i][j] = count;
            }
        }
    }
}