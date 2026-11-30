package BattleArena;

import BattleArena.entities.ComputerEntity;
import BattleArena.entities.Entity;
import BattleArena.screens.*;
import Characters.Character;
import Characters.CharacterClass;
import Characters.Mage;
import Characters.Assassin;
import Characters.Berserker;
import Characters.Knight;
import User.User;
import User.UserService;

import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {

    private static final int WIDTH = 1700;
    private static final int HEIGHT = 1035;

    private final CardLayout cardLayout;
    private final JPanel mainPanel;

    private final UserService userService = new UserService();

    private String username;
    private User user;

    private GameScreen gameScreen;

    public Frame() {
        setTitle("Battle Arena");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new StartingScreen(this), "START");
        mainPanel.add(new CharacterSelectScreen(this), "SELECT");

        add(mainPanel);

        showStartingScreen();
        setVisible(true);
    }

    public void showStartingScreen() {
        cardLayout.show(mainPanel, "START");
    }

    public void showCharacterSelectScreen(String enteredUsername) {
        if (enteredUsername == null || enteredUsername.isBlank()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a username.",
                    "Username required",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        username = enteredUsername.trim();
        cardLayout.show(mainPanel, "SELECT");
    }

    public void startGame(String characterChoice) {

        CharacterClass characterClass;

        switch (characterChoice.toLowerCase()) {
            case "knight":
                characterClass = CharacterClass.KNIGHT;
                break;
            case "assassin":
                characterClass = CharacterClass.ASSASSIN;
                break;
            case "mage":
                characterClass = CharacterClass.MAGE;
                break;
            case "berserker":
                characterClass = CharacterClass.BERSERKER;
                break;
            default:
                JOptionPane.showMessageDialog(
                        this,
                        "Unknown character: " + characterChoice
                );
                return;
        }

        try {
            user = userService.createUser(username, characterClass);

            CharacterClass computerClass = CharacterClass.values()[
                    new java.util.Random().nextInt(CharacterClass.values().length)];
            Character computer;

            switch (computerClass) {
                case MAGE:
                    computer = new Mage("Computer");
                    break;
                case ASSASSIN:
                    computer = new Assassin("Computer");
                    break;
                case KNIGHT:
                    computer = new Knight("Computer");
                    break;
                case BERSERKER:
                    computer = new Berserker("Computer");
                    break;

                default:
                    throw new IllegalStateException();

            }


            Game game = new Game(
                    user.getCharacter(),
                    computer,
                    user.getUsername()
            );

            String playerVisual = characterClass == CharacterClass.MAGE
                    ? "Mage" : characterClass.name();

            Entity playerEntity = new Entity(playerVisual);
            ComputerEntity computerEntity = new ComputerEntity(computerClass.name());
            if (gameScreen != null) {
                mainPanel.remove(gameScreen);
            }

            gameScreen = new GameScreen(
                    this,
                    game,
                    playerEntity,
                    computerEntity
            );

            mainPanel.add(gameScreen, "GAME");
            cardLayout.show(mainPanel, "GAME");

            mainPanel.revalidate();
            mainPanel.repaint();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Could not start game",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void showResultScreen(String winner, int rounds) {
        ResultScreen resultScreen = new ResultScreen(
                this,
                username,
                winner,
                rounds
        );

        mainPanel.add(resultScreen, "RESULT");
        cardLayout.show(mainPanel, "RESULT");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public void showMatchHistoryScreen() {
        MatchHistoryScreen historyScreen = new MatchHistoryScreen(this);

        mainPanel.add(historyScreen, "HISTORY");
        cardLayout.show(mainPanel, "HISTORY");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Frame::new);
    }
}