package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartScreenPanel extends JPanel {
    private StartScreenFrame parentFrame;

    public StartScreenPanel(StartScreenFrame parentFrame) {
        this.parentFrame = parentFrame;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createUIComponents();
    }

    private void createUIComponents() {
        JLabel titleLabel = new JLabel("Dinosaur game", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea instructionsText = new JTextArea();
        instructionsText.setText("ברוכים הבאים למשחק הדינוזאור!\n\n" +
                "מטרת המשחק: לשרוד כמה שיותר זמן מבלי להיתקע בקקטוסים.\n\n" +
                "הוראות הפעלה:\n" +
                "- לחץ על מקש הרווח (Space) כדי לקפוץ.\n" +
                "- ככל שתשרוד יותר זמן, המשחק יהפוך למהיר ומאתגר יותר.");
        instructionsText.setFont(new Font("Arial", Font.PLAIN, 18));
        instructionsText.setEditable(false);
        instructionsText.setBackground(Color.WHITE);
        instructionsText.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JButton startButton = new JButton("התחל משחק");
        startButton.setFont(new Font("Arial", Font.BOLD, 24));
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setFocusable(false);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentFrame.startGame();
            }
        });

        add(titleLabel);
        add(Box.createRigidArea(new Dimension(0, 30)));
        add(instructionsText);
        add(Box.createRigidArea(new Dimension(0, 40)));
        add(startButton);
    }
}



