package org.example;

import javax.swing.*;

public class GameWindow extends JFrame {
    public GameWindow(){
        setTitle("Dinosaur Game");
        setSize(800,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        GamePanel gamePanel = new GamePanel();
        add(gamePanel);

        gamePanel.startGame();

    }
}
