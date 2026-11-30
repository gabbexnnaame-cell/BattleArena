package BattleArena.screens;

import BattleArena.Frame;
import BattleArena.components.*;

import javax.swing.*;
import java.awt.*;

public class CharacterSelectScreen extends JPanel {

    private final Frame frame;

    public CharacterSelectScreen(Frame frame) {
        this.frame = frame;

        setLayout(null);
        setBackground(new Color(230, 230, 240));

        // Mage
        GameButton mageButton = new GameButton(
                "/BattleArena/ButtonImages/magebutton.png",
                300, 100
        );
        mageButton.setBounds(500, 600, 300, 100);
        mageButton.addActionListener(e -> frame.startGame("Mage"));
        add(mageButton);

        // Assassin
        GameButton assassinButton = new GameButton(
                "/BattleArena/ButtonImages/assassinbutton.png",
                300, 100
        );
        assassinButton.setBounds(500, 400, 300, 100);
        assassinButton.addActionListener(e -> frame.startGame("Assassin"));
        add(assassinButton);

        // Knight
        GameButton knightButton = new GameButton(
                "/BattleArena/ButtonImages/knightbutton.png",
                300, 100
        );
        knightButton.setBounds(900, 400, 300, 100);
        knightButton.addActionListener(e -> frame.startGame("Knight"));
        add(knightButton);

        // Berserker
        GameButton berserkerButton = new GameButton(
                "/BattleArena/ButtonImages/berserkerbutton.png",
                300, 100
        );
        berserkerButton.setBounds(900, 600, 300, 100);
        berserkerButton.addActionListener(e -> frame.startGame("Berserker"));
        add(berserkerButton);

        // Back
        GameButton backButton = new GameButton(
                "/BattleArena/ButtonImages/backbutton.png",
                300, 100
        );
        backButton.setBounds(50, 850, 400, 70);
        backButton.addActionListener(e -> frame.showStartingScreen());
        add(backButton);

        JLabel background = new JLabel();

        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("/BattleArena/BackgroundImages/CharacterSelectBackground.png"));

        Image scaledBackground = backgroundImage.getImage()
                .getScaledInstance(1700, 1000, Image.SCALE_SMOOTH);

        background.setIcon(new ImageIcon(scaledBackground));
        background.setBounds(0, 0, 1700, 1000);
        add(background);
    }
}