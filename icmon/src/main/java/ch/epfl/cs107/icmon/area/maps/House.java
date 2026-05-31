package ch.epfl.cs107.icmon.area.maps;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;

/**
 * Represents an in-game area named House. It sets up the area with specific actors like Garry positioned in the house.
 * Also, it introduces a Door which leads to Town from House, and it introduces the spawn point for the player
 * when they enter into the area.
 */

public class House extends ICMonArea {
    Door doorToTown = new Door(this,new DiscreteCoordinates(7,26),"town",new DiscreteCoordinates(3,1), new DiscreteCoordinates(4,1));
    Garry garry = new Garry(this, new DiscreteCoordinates(1,3));
    @Override
    public String getTitle() {
        return "house";
    }


    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(doorToTown);
        registerActor(garry);
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(5,5);
    }
}