
package BattleArena;

import Action.ActionType;
import Action.CombatAction;
import Characters.Character;
import Networking.Client;
import Networking.MatchResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {

    // Game characters
    private final Character player;
    private final Character computer;

    // Game information
    private final String playerName;
    private int rounds;

    // Game functionality
    private final Random random;
    private final Client client;

    // Turn management
    private boolean awaitingSupportAction = false;
    private boolean matchResultSent = false;

    // Stores the computer's actions for the current turn
    private final List<CombatAction> computerActionsThisTurn = new ArrayList<>();


    // Constructor
    public Game(Character player, Character computer, String playerName) {
        this.player = player;
        this.computer = computer;
        this.playerName = playerName;

        this.random = new Random();
        this.rounds = 0;
        this.client = new Client();
    }


    // ==========================================
    // PLAYER ACTIONS
    // ==========================================

    public List<String> performPlayerAction(CombatAction action) {

        List<String> messages = new ArrayList<>();

        if (isGameOver()) {
            return messages;
        }

        computerActionsThisTurn.clear();

        if (!getAvailableActions().contains(action)) {
            messages.add("That action is not available right now.");
            return messages;
        }

        // Execute the player's selected action
        messages.addAll(action.execute(player, computer));

        checkGameOver();

        if (isGameOver()) {
            return messages;
        }

        // First action: attack
        if (!awaitingSupportAction) {
            awaitingSupportAction = true;
        }

        // Second action: heal or block
        else {
            awaitingSupportAction = false;

            // Computer automatically takes its turn
            messages.addAll(performComputerTurn());
        }

        return messages;
    }


    // ==========================================
    // COMPUTER ACTIONS
    // ==========================================

    private List<String> performComputerTurn() {

        List<String> messages = new ArrayList<>();

        if (isGameOver()) {
            return messages;
        }

        rounds++;

        // Computer attack
        messages.addAll(computerTurn(1));
        checkGameOver();

        if (isGameOver()) {
            return messages;
        }

        // Computer heal or block
        messages.addAll(computerTurn(2));
        checkGameOver();

        return messages;
    }


    private List<String> computerTurn(int move) {

        List<CombatAction> actions = getAllowedActions(computer, move);

        if (actions.isEmpty()) {
            return List.of();
        }

        CombatAction action = actions.get(random.nextInt(actions.size()));

        // Remember the computer's selected action
        computerActionsThisTurn.add(action);

        return action.execute(computer, player);
    }

    public List<CombatAction> getComputerActionsThisTurn() {
        return new ArrayList<>(computerActionsThisTurn);
    }


    // ==========================================
    // AVAILABLE ACTIONS
    // ==========================================

    public List<CombatAction> getAvailableActions() {

        if (awaitingSupportAction) {
            return getAllowedActions(player, 2);
        }

        return getAllowedActions(player, 1);
    }


    private List<CombatAction> getAllowedActions(Character character, int move) {

        List<CombatAction> allowedActions = new ArrayList<>();
        List<CombatAction> actions = character.getActions();

        if (actions == null) {
            return allowedActions;
        }

        for (CombatAction action : actions) {

            if (action == null || !action.isAvailable()) {
                continue;
            }

            ActionType type = action.getType();

            if (move == 1 && type == ActionType.ATTACK) {
                allowedActions.add(action);

            } else if (move == 2 &&
                    (type == ActionType.HEAL || type == ActionType.BLOCK)) {
                allowedActions.add(action);
            }
        }

        return allowedActions;
    }


    // ==========================================
    // GAME STATUS
    // ==========================================

    public Character getPlayer() {
        return player;
    }

    public String getPlayerName() {
        return playerName;
    }


    public Character getComputer() {
        return computer;
    }

    public boolean isAwaitingSupportAction() {
        return awaitingSupportAction;
    }


    public boolean isGameOver() {
        return !player.isAlive() || !computer.isAlive();
    }


    public String getWinner() {

        if (!isGameOver()) {
            return null;
        }

        if (!player.isAlive() && !computer.isAlive()) {
            return "Draw";
        }

        if (player.isAlive()) {
            return playerName;
        }

        return computer.getName();
    }

    public int getRounds() {
        return rounds;
    }


    // ==========================================
    // GAME OVER AND MATCH HISTORY
    // ==========================================

    private void checkGameOver() {

        if (isGameOver() && !matchResultSent) {

            matchResultSent = true;

            sendMatchResult();
        }
    }

    private void sendMatchResult() {

        MatchResult result = new MatchResult(
                playerName,
                player.getCharacterClass().name(),
                computer.getCharacterClass().name(),
                getWinner(),
                rounds
        );

        client.sendMatchResult(result);
    }
}