package ch.epfl.cs107.icmon.area.maps;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

/**
 * Represents an in-game area named Town. It introduces doors which leads from Town to Lab, Arena, House, Shop.
 */
public final class Town extends ICMonArea {
    Door doorToLab = new Door(this, new DiscreteCoordinates(6,2), "lab", new DiscreteCoordinates(15,24));
    Door doorToArena = new Door(this, new DiscreteCoordinates(4,2), "arena", new DiscreteCoordinates(20,16));
    Door doorToHouse = new Door(this, new DiscreteCoordinates(2,2), "house", new DiscreteCoordinates(7,27));
    Door doorToShop = new Door(this, new DiscreteCoordinates(3, 2), "shop", new DiscreteCoordinates(25, 20));
    Door doorToGravelTown = new Door(this, new DiscreteCoordinates(12, 38), "graveltown", new DiscreteCoordinates(0, 19), new DiscreteCoordinates(0,20));
    Door doorToBedroom = new Door(this, new DiscreteCoordinates(8, 2), "bedroom", new DiscreteCoordinates(10, 13));
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(15, 15);
    }
    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(doorToLab);
        registerActor(doorToArena);
        registerActor(doorToHouse);
        registerActor(doorToShop);
        registerActor(doorToGravelTown);
        registerActor(doorToBedroom);
    }
    @Override
    public String getTitle() {
        return "town";
    }

}
