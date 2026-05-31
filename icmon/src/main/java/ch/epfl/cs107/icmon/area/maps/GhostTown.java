package ch.epfl.cs107.icmon.area.maps;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.pokemon.Charizard;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

/**
 * Represents an in-game area called GhostTown which is another area accesible from the left exit of Town.
 * It consists of a new Town which the main player can access - it contains no interactables or NPCs.
 */
public class GhostTown extends ICMonArea {
    Door doorToTown = new Door(this, new DiscreteCoordinates(4, 20), "town", new DiscreteCoordinates(12, 42), new DiscreteCoordinates(13,42));
    Charizard charizard = new Charizard(this, Orientation.DOWN, new DiscreteCoordinates(17,2),"charizard",1,30);

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(doorToTown);
        registerActor(charizard);
    }
    @Override
    public String getTitle() {
        return "graveltown";
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(13, 40);
    }
}
