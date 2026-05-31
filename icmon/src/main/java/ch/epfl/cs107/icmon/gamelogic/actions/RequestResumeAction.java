package ch.epfl.cs107.icmon.gamelogic.actions;


import ch.epfl.cs107.icmon.ICMon;

/**
 * Encapsulate the action of requesting the game state to resume after being paused.
 */
public class RequestResumeAction implements Action {
    private final ICMon.ICMonGameState gameState;
    public RequestResumeAction(ICMon.ICMonGameState gameState) {
        this.gameState = gameState;
    }
    @Override
    public void perform() {
        gameState.requestResume();
    }
}
