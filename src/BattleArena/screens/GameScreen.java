package BattleArena.screens;

import BattleArena.Frame;
import BattleArena.Game;
import BattleArena.components.*;
import BattleArena.entities.Entity;
import BattleArena.entities.ComputerEntity;

import Action.ActionType;
import Action.CombatAction;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GameScreen extends JPanel {

    private final Frame frame;
    private final Game game;

    private final Entity entity;
    private final ComputerEntity computerEntity;

    private final HPBar hpBar;
    private final HPBar cpHpBar;

    private JTextArea battleLog;
    private final GameButton[] actionButtons = new GameButton[3];


    private boolean resultShown = false;

    public GameScreen(
            Frame frame,
            Game game,
            Entity entity,
            ComputerEntity computerEntity
    ) {
        this.frame = frame;
        this.game = game;
        this.entity = entity;
        this.computerEntity = computerEntity;

        setLayout(null);

        // Background
        JLabel background = new JLabel();

        ImageIcon backgroundImage = new ImageIcon(
                getClass().getResource(
                        "/BattleArena/BackgroundImages/Moonlit Gothic Duel Arena.png"
                )
        );

        Image scaledBackground = backgroundImage.getImage()
                .getScaledInstance(1700, 1000, Image.SCALE_SMOOTH);

        background.setIcon(new ImageIcon(scaledBackground));
        background.setBounds(0, 0, 1700, 1000);
        add(background);


        // Player character
        entity.setBounds(250, 300, 350, 500);
        add(entity);

        // Computer character
        computerEntity.setBounds(1000, 300, 350, 500);
        add(computerEntity);

        // Player health bar
        hpBar = new HPBar();
        hpBar.setBounds(250, 230, 350, 55);
        add(hpBar);

        // Computer health bar
        cpHpBar = new HPBar();
        cpHpBar.setBounds(1000, 230, 350, 55);
        add(cpHpBar);

        // Action buttons
        int[] buttonY = {700, 800, 900};

        for (int i = 0; i < actionButtons.length; i++) {

            GameButton button = new GameButton(
                    "/BattleArena/ButtonImages/attackbutton.png",
                    550, 65
            );

            button.setBounds(100, buttonY[i], 550, 65);
            button.setVisible(false);

            final int index = i;
            button.addActionListener(e -> performAction(index));

            actionButtons[i] = button;
            add(button);
        }

        // Exit button
        // Back
        GameButton backButton = new GameButton(
                "/BattleArena/ButtonImages/backbutton.png",
                300, 100
        );
        backButton.setBounds(50, 50, 400, 70);
        backButton.addActionListener(e -> frame.showStartingScreen());
        add(backButton);

        createBattleLog();

        // Keep background behind everything
        setComponentZOrder(background, getComponentCount() - 1);

        addLog("===== BATTLE LOG =====");
        addLog("The battle has started!");
        addLog(game.getPlayer().getName() + " vs " + game.getComputer().getName());

        updateHP();
        refreshActions();
    }

    private void refreshActions() {

        if (game.isGameOver()) {
            finishGame();
            return;
        }

        List<CombatAction> availableActions = game.getAvailableActions();

        for (int i = 0; i < actionButtons.length; i++) {

            if (i < availableActions.size()) {

                CombatAction action = availableActions.get(i);
                GameButton button = actionButtons[i];

                String imageName = switch (action.getType()) {
                    case ATTACK -> "attackbutton";
                    case BLOCK -> "blockbutton";
                    case HEAL -> "healbutton";
                    default -> "attackbutton";
                };

                button.setButtonImage(
                        "/BattleArena/ButtonImages/" + imageName + ".png",
                        550, 65
                );

                button.setText(action.getDescription());
                button.setEnabled(action.isAvailable());
                button.setVisible(true);

            } else {
                actionButtons[i].setVisible(false);
            }
        }

        if (game.isAwaitingSupportAction()) {
            addLog("Choose your support action: Heal or Block.");
        } else {
            addLog("Choose an attack.");
        }

        revalidate();
        repaint();
    }

    private void performAction(int buttonIndex) {

        if (game.isGameOver()) {
            return;
        }

        List<CombatAction> availableActions = game.getAvailableActions();

        if (buttonIndex < 0 || buttonIndex >= availableActions.size()) {
            return;
        }

        CombatAction selectedAction = availableActions.get(buttonIndex);

        if (!selectedAction.isAvailable()) {
            return;
        }

        // Play player animation
        if (selectedAction.getType() == ActionType.ATTACK) {
            entity.attack();

        } else if (selectedAction.getType() == ActionType.BLOCK) {
            entity.shield();

        } else if (selectedAction.getType() == ActionType.HEAL) {
            entity.heal();
        }

        // Execute player's action and computer's turn
        List<String> messages = game.performPlayerAction(selectedAction);

        for (String message : messages) {
            addLog(message);
        }

        updateHP();

        // Get the computer's actions
        List<CombatAction> computerActions =
                game.getComputerActionsThisTurn();

        // Play computer animations
        if (!computerActions.isEmpty()) {

            // Prevent the player from clicking during computer animations
            for (JButton button : actionButtons) {
                button.setEnabled(false);
            }

            playComputerAnimations(computerActions, 0, () -> {

                updateHP();

                if (game.isGameOver()) {
                    finishGame();
                } else {
                    refreshActions();
                }
            });

            return;
        }

        if (game.isGameOver()) {
            finishGame();
        } else {
            refreshActions();
        }
    }

    private void playComputerAnimations(
            List<CombatAction> actions,
            int index,
            Runnable onComplete) {

        // All computer animations have finished
        if (index >= actions.size()) {
            onComplete.run();
            return;
        }

        CombatAction action = actions.get(index);

        int duration;

        // Play the matching computer animation
        if (action.getType() == ActionType.ATTACK) {

            computerEntity.attack();
            duration = 500;

        } else if (action.getType() == ActionType.BLOCK) {

            computerEntity.shield();
            duration = 2000;

        } else if (action.getType() == ActionType.HEAL) {

            computerEntity.heal();
            duration = 1000;

        } else {

            playComputerAnimations(actions, index + 1, onComplete);
            return;
        }

        // Wait until the current animation finishes
        Timer animationTimer = new Timer(duration + 50, e ->
                playComputerAnimations(actions, index + 1, onComplete)
        );

        animationTimer.setRepeats(false);
        animationTimer.start();
    }

    private void finishGame() {

        if (resultShown) {
            return;
        }

        resultShown = true;

        for (JButton button : actionButtons) {
            button.setEnabled(false);
            button.setVisible(false);
        }

        String winner = game.getWinner();

        addLog("===== GAME OVER =====");

        if ("Draw".equals(winner)) {
            addLog("The match ended in a draw!");
        } else {
            addLog(winner + " wins!");
        }

        addLog("Rounds: " + game.getRounds());

        Timer resultTimer = new Timer(1200, e ->
                frame.showResultScreen(winner, game.getRounds())
        );

        resultTimer.setRepeats(false);
        resultTimer.start();
    }

    private void createBattleLog() {

        battleLog = new JTextArea();

        battleLog.setEditable(false);
        battleLog.setLineWrap(true);
        battleLog.setWrapStyleWord(true);

        battleLog.setOpaque(false);
        battleLog.setBackground(new Color(0, 0, 0, 0));
        battleLog.setForeground(Color.WHITE);

        battleLog.setFont(new Font("Georgia", Font.PLAIN, 20));

        JScrollPane logScrollPane = new JScrollPane(battleLog);

        logScrollPane.setBounds(1250, 750, 450, 250);
        logScrollPane.setOpaque(false);
        logScrollPane.setBackground(new Color(0, 0, 0, 0));
        logScrollPane.setBorder(null);
        logScrollPane.getViewport().setOpaque(false);

        logScrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        add(logScrollPane);
    }

    private void addLog(String message) {

        battleLog.append(message + "\n");

        battleLog.setCaretPosition(
                battleLog.getDocument().getLength()
        );
    }

    private void updateHP() {

        hpBar.updateHealth(
                game.getPlayer().getHp(),
                game.getPlayer().getMaxHp()
        );

        cpHpBar.updateHealth(
                game.getComputer().getHp(),
                game.getComputer().getMaxHp()
        );
    }
}