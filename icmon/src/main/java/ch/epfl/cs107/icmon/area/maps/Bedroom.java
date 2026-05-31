package ch.epfl.cs107.icmon.area.maps;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;


/**
 * Represents an in-game area called Bedroom.
 */
public class Bedroom extends ICMonArea {
    Door doorToTown = new Door(this, new DiscreteCoordinates(10, 12), "town", new DiscreteCoordinates(8, 0), new DiscreteCoordinates(9,0));

    @Override
    protected void createArea() {
        registerActor(new Background(this));
//        registerActor(new Foreground(this));
        registerActor(doorToTown);
    }
    @Override
    public String getTitle() {
        return "bedroom";
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return null;
    }
}
