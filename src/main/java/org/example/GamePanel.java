package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable, KeyListener {
    private Dinosaur dinosaur;
    private ArrayList<Cactus> cacti;
    private Thread gameThread;
    private boolean running;
    private int frameCount = 0;
    private int score = 0;
    private int currrentSpeed = 5;
    private boolean gameOver = false;
    private int highScore = 0;
    private int nextSpawnFrame = 100;
    private int minSpawnDistance = 60;
    private int maxSpawnDistance = 150;

    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);

        dinosaur = new Dinosaur(50, 250, 40, 40);
        cacti = new ArrayList<>();
        cacti.add(new Cactus(800, 250, 30, 40, currrentSpeed));
    }

    public void startGame() {
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (running) {
            if (!gameOver) {
                update();
            }
            repaint();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        dinosaur.update();
        frameCount++;
        if (frameCount % 5 == 0) {
            score++;
            if (score % 100 == 0 && score > 0) {
                currrentSpeed += 1;
                if (maxSpawnDistance > 80) {
                    maxSpawnDistance -= 10;
                }
                for (Cactus cactus : cacti) {
                    cactus.setSpeed(currrentSpeed);
                }
                System.out.println("Difficulty level increased" + currrentSpeed);
            }
        }
            if (frameCount >= nextSpawnFrame) {
                cacti.add(new Cactus(800, 250, 30, 40, currrentSpeed));

                int randomInterval = (int) (Math.random() * (maxSpawnDistance - minSpawnDistance + 1)) + minSpawnDistance;
                nextSpawnFrame = frameCount + randomInterval;
            }

            for (int i = 0; i < cacti.size(); i++) {
                Cactus cactus = cacti.get(i);
                cactus.update();

                if (dinosaur.getBounds().intersects(cactus.getBounds())) {
                    gameOver = true;
                    if (score > highScore) {
                        highScore = score;
                    }
                    System.out.println("Game over! score;" + score + "high score; " + highScore);
                }
                if (cactus.isOffScreen()) {
                    cacti.remove(i);
                    i--;
                }
            }
        }

        protected void paintComponent (Graphics graphics){
            super.paintComponent(graphics);
            setBackground(Color.WHITE);

            graphics.setColor(Color.BLACK);
            graphics.drawLine(0, 290, 800, 290);

            dinosaur.draw(graphics);
            for (Cactus cactus : cacti) {
                cactus.draw(graphics);
            }
//        graphics.setColor(Color.RED);
//        Rectangle dBox = dinosaur.getBounds();
//        graphics.drawRect(dBox.x,dBox.y,dBox.width,dBox.height);

//        for (Cactus cactus:cacti){
//            Rectangle cBox = cactus.getBounds();
//            graphics.drawRect(cBox.x,cBox.y,cBox.width,cBox.height);
//        }
            graphics.setColor(Color.BLACK);
            graphics.setFont(new Font("Ariel", Font.BOLD, 20));
            graphics.drawString("Score:" + score, 650, 30);
            graphics.setFont(new Font("Ariel", Font.BOLD, 20));
            graphics.setColor(Color.BLACK);
            graphics.drawString("last score: " + highScore, 480, 30);

            if (gameOver) {
                graphics.setFont(new Font("Ariel", Font.BOLD, 50));
                graphics.setColor(Color.RED);
                graphics.drawString("GAME OVER", 250, 150);
            }
        }
        @Override
        public void keyPressed (KeyEvent e){
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (gameOver) {
                    restartGame();
                } else {
                    dinosaur.jump();
                }
            }
        }
        public void restartGame () {
            score = 0;
            frameCount = 0;
            currrentSpeed = 5;
            maxSpawnDistance = 150;
            minSpawnDistance = 60;
            nextSpawnFrame = 100;
            cacti.clear();
            dinosaur = new Dinosaur(50, 250, 40, 40);
            gameOver = false;


        }
        @Override
        public void keyTyped (KeyEvent e){
        }
        @Override
        public void keyReleased (KeyEvent e){
        }
    }

