package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.play.engine.PauseMenu;

/**
 * Provides an action that sets or assigns a specific pause menu to the game state within the
 * game when the perform() method is invoked.
 */
public class SetPauseMenu implements Action {
    private final ICMon.ICMonGameState gameState; // calling functionalities of game state
    private final PauseMenu pauseMenu; // calling functionalities of Pause menu

    /**
     * Constructor for SetPauseMenu class
     * @param gameState checks if events are running or if events are paused, resumed, suspended etc.
     * @param pauseMenu allows for events to access the pause functionality
     */
    public SetPauseMenu(ICMon.ICMonGameState gameState, PauseMenu pauseMenu) {
        this.gameState = gameState;
        this.pauseMenu = pauseMenu;
    }
    @Override
    public void perform() {
        gameState.setPauseMenu(pauseMenu);
    }
}
