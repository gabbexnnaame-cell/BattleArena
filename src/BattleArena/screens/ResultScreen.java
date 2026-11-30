package BattleArena.screens;

import BattleArena.Frame;
import BattleArena.components.*;

import javax.swing.*;
import java.awt.*;

public class ResultScreen extends JPanel {

    public ResultScreen(
            Frame frame,
            String username,
            String winner,
            int rounds
    ) {
        setLayout(null);
        setBackground(new Color(230, 230, 240));


        JLabel title = new JLabel("GAME OVER");
        title.setFont(new Font("Serif", Font.BOLD, 55));
        title.setForeground(new Color(40, 40, 60));
        title.setBounds(400, 220, 900, 100);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        String resultText;

        if ("Draw".equals(winner)) {
            resultText = "It's a Draw!";
        } else if (username.equals(winner)) {
            resultText = username + " Wins!";
        } else {
            resultText = "Computer Wins!";
        }

        JLabel result = new JLabel(resultText);
        result.setFont(new Font("Serif", Font.BOLD, 42));
        result.setForeground(new Color(40, 40, 60));
        result.setBounds(400, 360, 900, 70);
        result.setHorizontalAlignment(SwingConstants.CENTER);
        add(result);

        JLabel roundsLabel = new JLabel("Rounds played: " + rounds);
        roundsLabel.setFont(new Font("Serif", Font.BOLD, 28));
        roundsLabel.setForeground(new Color(40, 40, 60));
        roundsLabel.setBounds(400, 450, 900, 50);
        roundsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(roundsLabel);

        GameButton historyButton = new GameButton("Match History");
        historyButton.setBounds(650, 570, 400, 70);
        historyButton.addActionListener(e ->
                frame.showMatchHistoryScreen()
        );
        add(historyButton);

        GameButton menuButton = new GameButton("Main Menu");
        menuButton.setBounds(650, 670, 400, 70);
        menuButton.addActionListener(e ->
                frame.showStartingScreen()
        );
        add(menuButton);


    }
}