package ch.epfl.cs107.icmon.gamelogic.actions;


import ch.epfl.cs107.icmon.ICMon;

/**
 * Allows for the request to pause the game at any given time.
 */
public class RequestPauseAction implements Action {
    private final ICMon.ICMonGameState gameState;
    public RequestPauseAction(ICMon.ICMonGameState gameState) {
        this.gameState = gameState;
    }
    @Override
    public void perform() {
        gameState.requestPause();
    }
}
