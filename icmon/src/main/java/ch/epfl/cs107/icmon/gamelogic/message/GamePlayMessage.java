package ch.epfl.cs107.icmon.gamelogic.message;

import ch.epfl.cs107.icmon.ICMon;

/**
 * Allows specific actions or events to be triggered within the game state when different types of messages are processed.
 */
public abstract class GamePlayMessage {
    private final ICMon.ICMonGameState gameState;

    public abstract void process(ICMon.ICMonGameState gameState);
    public GamePlayMessage(ICMon.ICMonGameState gameState) {
        this.gameState = gameState;
    };
}
