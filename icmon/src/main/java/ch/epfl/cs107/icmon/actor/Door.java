package ch.epfl.cs107.icmon.actor;

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.ArrayList;
import java.util.List;
/**
 * Represents the passageway between the different areas in the game. It manages the destination area information,
 * currently occupied cells, and handles interactions for the player's movements between the areas.
 */

public class Door extends AreaEntity {
    private final String destinationArea; // name of the destination area after entering the door
    private final DiscreteCoordinates destinationCoords; // coordinates of the destination to be reached
    List<DiscreteCoordinates> allCoords = new ArrayList<>();

    /**
     * Constructor for Door Class
     *
     * @param area        Area in which Door exists
     * @param position    Initial coordinates of the Door
     */
    public Door(Area area, DiscreteCoordinates destinationCoords, String destinationArea,  DiscreteCoordinates position, DiscreteCoordinates... allOccupiedCell) {
        super(area, Orientation.UP, position);
        for (DiscreteCoordinates cell : allOccupiedCell) {
            allCoords.add(cell);
        }
        this.destinationCoords = destinationCoords;
        this.destinationArea = destinationArea;
        allCoords.add(position);
    }
    public DiscreteCoordinates getDestinationCoords() {
        return destinationCoords;
    }

    public String getDestinationArea() {
        return destinationArea;
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return allCoords;
    } //coordinates of the area the player is in before entering the door
    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return false;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
    @Override
    public void draw(Canvas canvas) {

    }
}
