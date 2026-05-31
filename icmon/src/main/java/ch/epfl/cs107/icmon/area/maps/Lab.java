package ch.epfl.cs107.icmon.area.maps;


import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
/**
 * Represents an in-game area named Lab. It sets up the area with specific actors like Professor Oak positioned
 * in the lab. Also, it introduces a Door which leads to Town from Lab and it introduces the spawn point for the
 * player when they enter into the area.
 */

public class Lab extends ICMonArea {
    Door doorToTown = new Door(this, new DiscreteCoordinates(15,23),"town", new DiscreteCoordinates(6,1), new DiscreteCoordinates(7,1) );
    ProfOak profOak = new ProfOak(this, Orientation.DOWN,new DiscreteCoordinates(11, 7));

    @Override
    public String getTitle() {
        return "lab";
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(doorToTown);
        registerActor(profOak);
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(7,1);
    }
}

