package org.example;

import javax.swing.*;
import java.awt.*;

public class StartScreenFrame extends JFrame {

    public StartScreenFrame() {
        setTitle("Dinosaur game - start screen");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        StartScreenPanel panel = new StartScreenPanel(this);
        add(panel);
    }

    public void startGame() {
        this.dispose();

        GameWindow gameWindow = new GameWindow();
        gameWindow.setVisible(true);
    }
}
