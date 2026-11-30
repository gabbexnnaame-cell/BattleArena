package BattleArena.screens;

import BattleArena.Frame;
import BattleArena.components.*;

import javax.swing.*;
import java.awt.*;

public class StartingScreen extends JPanel {

    private final Frame frame;

    public StartingScreen(Frame frame) {
        this.frame = frame;

        setLayout(null);
        setBackground(new Color(230, 230, 240));

        JLabel usernameLabel = new JLabel("Enter Username:");
        usernameLabel.setFont(new Font("Serif", Font.BOLD, 25));
        usernameLabel.setForeground(new Color(255, 255, 255));
        usernameLabel.setBounds(600, 470, 500, 35);
        usernameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(usernameLabel);

        JTextField usernameField = new JTextField();
        usernameField.setFont(new Font("Serif", Font.PLAIN, 24));
        usernameField.setHorizontalAlignment(SwingConstants.CENTER);
        usernameField.setBounds(600, 510, 500, 50);
        add(usernameField);

        GameButton startButton = new GameButton(
                "/BattleArena/ButtonImages/playbutton.png",
                400, 120
        );

        startButton.setBounds(650, 590, 400, 100);

        startButton.addActionListener(e ->
                frame.showCharacterSelectScreen(usernameField.getText())
        );

        add(startButton);

        GameButton historyButton = new GameButton(
                "/BattleArena/ButtonImages/matchhistorybutton.png",
                400, 130
        );

        historyButton.setBounds(650, 700, 400, 100);

        historyButton.addActionListener(e ->
                frame.showMatchHistoryScreen()
        );

        add(historyButton);

        GameButton quitButton = new GameButton(
                "/BattleArena/ButtonImages/quitbutton.png",
                400, 120
        );

        quitButton.setBounds(650, 810, 400, 100);

        quitButton.addActionListener(e -> System.exit(0));

        add(quitButton);

        JLabel background = new JLabel();

        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("/BattleArena/BackgroundImages/startingScreen image.png"));

        Image scaledBackground = backgroundImage.getImage()
                .getScaledInstance(1700, 1000, Image.SCALE_SMOOTH);

        background.setIcon(new ImageIcon(scaledBackground));
        background.setBounds(0, 0, 1700, 1000);
        add(background);


    }
}