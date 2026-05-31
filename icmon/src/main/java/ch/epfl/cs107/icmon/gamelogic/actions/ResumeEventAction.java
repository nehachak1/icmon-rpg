package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.ICMon;

/**
 * Encapsulate the action of resuming events within the game, allowing events that were previously suspended
 * or paused to resume their execution.
 */
public class ResumeEventAction implements Action {
    private final ICMon.ICMonGameState gameState;
    public ResumeEventAction(ICMon.ICMonGameState gameState) {
        this.gameState = gameState;
    }
    @Override
    public void perform() {
        gameState.resumeAllEvents();
    }
}
