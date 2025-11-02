package com.minesweeper.ui;

import com.minesweeper.domain.GameState;
import com.minesweeper.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class GameConsole {

    @Autowired
    private GameService gameService;

    public void startGame() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("欢迎来到扫雷游戏！");
        System.out.print("请输入游戏区域大小: ");
        int size = scanner.nextInt();
        System.out.print("请输入地雷数量: ");
        int mineCount = scanner.nextInt();

        GameState gameState = gameService.initializeGame(size, mineCount);

        System.out.println("游戏开始！");

        while (!gameState.isGameOver() && !gameState.isGameWon()) {
            gameService.displayGame(gameState);
            System.out.println("请输入要点击的坐标 (格式: x y): ");

            try {
                int x = scanner.nextInt();
                int y = scanner.nextInt();

                if (x < 0 || x >= size || y < 0 || y >= size) {
                    System.out.println("坐标超出范围，请重新输入！");
                    continue;
                }

                gameState = gameService.makeMove(x, y, gameState);

            } catch (Exception e) {
                System.out.println("输入格式错误，请重新输入！");
                scanner.nextLine();
            }
        }

        // 游戏结束处理
        if (gameState.isGameOver()) {
            gameService.displayGame(gameState);
            System.out.println("BOOM! 游戏失败！");
        } else if (gameState.isGameWon()) {
            gameService.displayGame(gameState);
            System.out.println("恭喜！游戏胜利！");
        }

        scanner.close();
    }
}