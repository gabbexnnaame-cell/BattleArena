package BattleArena.screens;

import BattleArena.Frame;
import BattleArena.components.*;
import Networking.MatchHistory;
import Networking.MatchResult;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MatchHistoryScreen extends JPanel {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public MatchHistoryScreen(Frame frame) {

        setLayout(null);
        setBackground(new Color(230, 230, 240));


        JLabel title = new JLabel("MATCH HISTORY");
        title.setFont(new Font("Serif", Font.BOLD, 45));
        title.setForeground(new Color(40, 40, 60));
        title.setBounds(400, 120, 900, 80);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title);

        JTextArea historyText = new JTextArea();

        historyText.setEditable(false);
        historyText.setFont(new Font("Monospaced", Font.PLAIN, 18));
        historyText.setForeground(new Color(40, 40, 60));
        historyText.setBackground(new Color(245, 245, 250));
        historyText.setMargin(new Insets(15, 15, 15, 15));
        historyText.setLineWrap(true);
        historyText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(historyText);
        scrollPane.setBounds(250, 230, 1200, 550);
        add(scrollPane);

        loadHistory(historyText);

        GameButton backButton = new GameButton("Back");
        backButton.setBounds(650, 810, 400, 65);
        backButton.addActionListener(e ->
                frame.showStartingScreen()
        );
        add(backButton);


    }

    private void loadHistory(JTextArea historyText) {

        MatchHistory history = new MatchHistory();

        try {
            List<MatchResult> matches = history.getMatchHistory();

            if (matches.isEmpty()) {
                historyText.setText("No matches have been saved yet.");
                return;
            }

            StringBuilder output = new StringBuilder();

            for (int i = matches.size() - 1; i >= 0; i--) {

                MatchResult match = matches.get(i);

                output.append("MATCH ")
                        .append(matches.size() - i)
                        .append("\n");

                output.append("Player: ")
                        .append(match.getPlayerName())
                        .append("\n");

                output.append("Player character: ")
                        .append(match.getPlayerCharacter())
                        .append("\n");

                output.append("Computer character: ")
                        .append(match.getComputerCharacter())
                        .append("\n");

                output.append("Winner: ")
                        .append(match.getWinner())
                        .append("\n");

                output.append("Rounds: ")
                        .append(match.getRounds())
                        .append("\n");

                output.append("Date: ")
                        .append(match.getDateTime().format(DATE_FORMAT))
                        .append("\n");

                output.append("----------------------------------------\n\n");
            }

            historyText.setText(output.toString());
            historyText.setCaretPosition(0);

        } catch (IOException | RuntimeException ex) {
            historyText.setText(
                    "Could not load match history:\n" + ex.getMessage()
            );
        }
    }
}