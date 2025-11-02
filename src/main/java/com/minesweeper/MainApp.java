package com.minesweeper;

import com.minesweeper.ui.GameConsole;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        GameConsole gameConsole = context.getBean(GameConsole.class);
        gameConsole.startGame();
    }
}