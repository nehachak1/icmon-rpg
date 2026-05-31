package ch.epfl.cs107.icmon.area.maps;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.pokemon.Bulbizarre;
import ch.epfl.cs107.icmon.actor.pokemon.Latios;
import ch.epfl.cs107.icmon.actor.pokemon.Nidoqueen;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

/**
 * Represents an in-game area called Arena. It sets up the area with specific actors, such as Bulbizarre,
 * a Door leading to Town from arena, and it introduces the spawn point for the player when they enter into the area.
 */
public class Arena extends ICMonArea {
    Bulbizarre bulbizarre = new Bulbizarre(this, Orientation.DOWN, new DiscreteCoordinates(6,6),"bulbizarre",3,30);
    Latios latios = new Latios(this,Orientation.DOWN, new DiscreteCoordinates(5,6),"latios",2,30);
    Nidoqueen nidoqueen = new Nidoqueen(this,Orientation.DOWN, new DiscreteCoordinates(4,6),"nidoqueen",1,30);
    Door doorToTown = new Door(this,new DiscreteCoordinates(20,15),"town",new DiscreteCoordinates(4,1), new DiscreteCoordinates(5,1));

    @Override
    public String getTitle() {
        return "arena";
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(bulbizarre);
        registerActor(latios);
        registerActor(nidoqueen);
        registerActor(doorToTown);
    }

    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(4,2);
    }
}