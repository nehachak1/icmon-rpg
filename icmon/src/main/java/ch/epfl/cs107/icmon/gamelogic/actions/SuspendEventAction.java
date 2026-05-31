package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.ICMon;

/**
 * Encapsulates an action to suspend or pause all ongoing events in the game.
 */
public class SuspendEventAction implements Action {
    private final ICMon.ICMonGameState gameState;
    public SuspendEventAction(ICMon.ICMonGameState gameState) {
        this.gameState = gameState;
    }
    @Override
    public void perform() {
        gameState.suspendAllEvents();
    }
}
