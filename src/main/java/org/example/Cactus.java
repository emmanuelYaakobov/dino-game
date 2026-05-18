package org.example;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Cactus extends GameObject {
    private int speed;
    private Image image;

    // החלק הזה (הבנאי) כולל את פקודת ה-super שפותרת את הקו האדום
    public Cactus(int x, int y, int width, int height, int speed) {
        super(x, y, width, height);
        this.speed = speed;
        if (image == null) {
            try {
                java.net.URL imgURL = getClass().getResource("/cactus.png");
                if (imgURL != null) {
                    image = new ImageIcon(imgURL).getImage();
                } else {
                    System.out.println("תמונת הקקטוס לא נמצאה!");
                }
            } catch (Exception e) {
                System.out.println("שגיאה בטעינה!");
            }
        }
    }

    @Override
    public void update() {
        x -= speed;
    }

    @Override
    public void draw(Graphics g) {
        if (image != null) {
            g.drawImage(image, x, y, width, height, null);
        } else {
            g.setColor(Color.GREEN);
            g.fillRect(x, y, width, height);
        }
    }

    public boolean isOffScreen() {
        return x + width < 0;
    }
    public void setSpeed(int newSpeed){
        this.speed=newSpeed;
    }
}