package org.example;


import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StartScreenFrame startScreen = new StartScreenFrame();
            startScreen.setVisible(true);
        });
    }
}
//ושהמרחק בין הקקטוסים יקטן ויהיה יותר קשה לתזמן את הקפיצה
// לנסות לסדר את המהירות של הדינוזאור רק בשביל להיות בטוח
// ולנסות להוסיף enemy בשביל היצירתיות