package ch.epfl.cs107.icmon.gamelogic.fights;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.actions.AttackAction;
import ch.epfl.cs107.icmon.graphics.ICMonFightActionSelectionGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightArenaGraphics;
import ch.epfl.cs107.icmon.graphics.ICMonFightTextGraphics;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;
import java.util.List;

/**
 * Encapsulates the mechanics and flow of a Pokémon battle, including action selection, execution,
 * damage calculation, and displaying battle-related information.
 */
public class ICMonFight extends PauseMenu {
    private Pokemon pokemonOfPlayer; // Pokemon the player fights with
    private final Pokemon opponent; // Pokemon of the opponent
    private float timer;
    private BattleState currentState = BattleState.INTRODUCTION; // Introduction of the Battle
    private ICMonFightAction selectedAction; // action under consideration in the fight
    private ICMonFightAction automaticallySelectedAttackByOpponent; // Opponent selectes attack by default
    private ICMonFightArenaGraphics arena; // fight area initialization
    private String displayedText;
    private String temporaryText;
    private float currentCameraScale = 13; // zoom factor
    private Keyboard keyboard;
    private boolean isSelected= false;
    private List<ICMonFightAction> pokemonActions; // actions the player can use in a fight

    private ICMonFightActionSelectionGraphics actionSelector; // allows for the selection of an action
    private boolean isRunning = true;

    /**
     * Constructor for ICMonFight class
     * @param pokemonOfPlayer the Pokémon the player uses to fight the battle
     * @param opponent Pokémon the opponent uses to fight the player's Pokémon
     */
    public ICMonFight(Pokemon pokemonOfPlayer, Pokemon opponent) {
        this.pokemonOfPlayer = pokemonOfPlayer;
        this.pokemonActions = pokemonOfPlayer.getActions();
        this.opponent = opponent;
        this.timer = 5f;
        this.arena = new ICMonFightArenaGraphics(currentCameraScale, pokemonOfPlayer.properties(), opponent.properties());
    }

      @Override
    public void update(float deltaTime) {

        keyboard = getKeyboard();
        Button spaceBar = keyboard.get(Keyboard.SPACE);
        Button enter = keyboard.get(Keyboard.ENTER);
        switch (currentState) {
            case INTRODUCTION:
                displayedText = "Welcome to the fight";
                if (spaceBar.isPressed()) {
                    currentState = BattleState.SELECTION_ACTION;
                }
                break;

            case SELECTION_ACTION:
                currentCameraScale = 0;

                if (!isSelected) {
                    actionSelector = new ICMonFightActionSelectionGraphics(CAMERA_SCALE_FACTOR, keyboard, pokemonOfPlayer.getActions());
                    isSelected = true;
                }
                    arena.setInteractionGraphics(actionSelector);
                    actionSelector.update(deltaTime);
                if (enter.isPressed()) {
                    if (actionSelector.choice() == null) {
                        currentState = BattleState.CONCLUSION;
                    }
                    selectedAction = actionSelector.choice();
                    currentState = BattleState.EXECUTION_ACTION;
                }
                break;
            case EXECUTION_ACTION:
                boolean completedCombatActionByPokemonPlayer = selectedAction.executeAction(opponent);
                currentCameraScale = 0;
                if (opponent.isDead()) {
                    temporaryText = "The Player has won the fight";
                    currentState = BattleState.CONCLUSION;
                } else if (completedCombatActionByPokemonPlayer) {
                    currentState = BattleState.OPPONENT_ACTION;
                    opponent.sethp((int) (opponent.properties().hp() - pokemonOfPlayer.properties().damage()));
                } else {
                    temporaryText = "The player decided not to continue the fight";
                    currentState = BattleState.CONCLUSION;
                }
                break;

            case OPPONENT_ACTION:
                for (ICMonFightAction action : opponent.getActions()) {
                    if (action.getClass() == AttackAction.class) {
                        automaticallySelectedAttackByOpponent = action;
                    }
                }
                currentCameraScale = 0;
                    boolean completedCombatActionByOpponent = automaticallySelectedAttackByOpponent.executeAction(pokemonOfPlayer);
                    if (pokemonOfPlayer.isDead()) {
                        temporaryText = "The opponent has won the fight";
                        currentState = BattleState.CONCLUSION;
                    } else if (completedCombatActionByOpponent) {
                        pokemonOfPlayer.sethp((int) (pokemonOfPlayer.properties().hp() - opponent.properties().damage()));
                        currentState = BattleState.SELECTION_ACTION;
                    } else {
                        temporaryText = "The opponent decided not to continue the fight";
                        currentState = BattleState.CONCLUSION;
                }
                break;

            case CONCLUSION:
                displayedText = temporaryText;
                currentCameraScale = CAMERA_SCALE_FACTOR;
                if (spaceBar.isPressed()) {
                    end();
                }
                break;
        }
        super.update(deltaTime);

    }
    public boolean isRunning() {
        return isRunning;
    }
    @Override
    public void end() {
        isRunning = false;
    }
    @Override
    protected void drawMenu(Canvas c) {
        arena.draw(c);
        arena.setInteractionGraphics(new ICMonFightTextGraphics(currentCameraScale, displayedText));
    }
    /**
     * The sequence of actions that will take place when a battle is initiated
     */
    public enum BattleState {
    INTRODUCTION,
    SELECTION_ACTION,
    EXECUTION_ACTION,
    OPPONENT_ACTION,
    CONCLUSION,
    }
}
