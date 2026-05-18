package org.example;

import javax.swing.*;
import java.awt.*;

public class Dinosaur extends GameObject {
    private int velocityY = 0;
    private final int gravity = 1;
    private final int jumpStrength = -20;
    private final int groundY;
    private Image image;

    public Dinosaur(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.groundY = y;
        java.net.URL imgURL = getClass().getResource("/dino.png");
        if (imgURL != null) {
            image = new ImageIcon(imgURL).getImage();
        } else {
            System.err.println("dino.png is not found");
        }
    }

    public void jump() {
        if (this.y == groundY) {
            velocityY = jumpStrength;
        }
    }

    @Override
    public void update() {
        velocityY += gravity;
        y += velocityY;
        if (y >= groundY) {
            y = groundY;
            velocityY = 0;
        }
    }

    @Override
    public void draw(Graphics graphics) {
        if (image != null) {
            graphics.drawImage(image, x, y, width, height, null);
        } else {
            graphics.setColor(Color.BLUE);
            graphics.fillRect(x, y, width, height);
        }
    }
    public Rectangle getBounds(){
        return new Rectangle(x+5,y+5,width-15,height-10);
    }
}