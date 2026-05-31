package ch.epfl.cs107.icmon.gamelogic.message;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

/**
 * Facilitate the transition between game areas when a player passes through a door,
 * ensuring that the player moves to the intended location in the designated area.
 */
public class PassDoorMessage extends GamePlayMessage {
    private final String destinationArea;
    private final DiscreteCoordinates destinationCoords;
    private final ICMon.ICMonGameState gameState;

    /**
     * Constructor for PassDoorMessage class
     * @param destinationArea name of the destination area
     * @param destinationCoords coordinates of the destination area on the map
     * @param gameState checks if events are running or if events are paused, resumed, suspended etc.
     */
    public PassDoorMessage(String destinationArea, DiscreteCoordinates destinationCoords, ICMon.ICMonGameState gameState) {
        super(gameState);
        this.destinationArea = destinationArea;
        this.destinationCoords = destinationCoords;
        this.gameState = gameState;
    }

    @Override
    public void process(ICMon.ICMonGameState gameState) {
        gameState.switchArea(destinationArea, destinationCoords);
    }
}
