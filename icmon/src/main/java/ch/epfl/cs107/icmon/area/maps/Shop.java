package ch.epfl.cs107.icmon.area.maps;


import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.pokemon.Latios;
import ch.epfl.cs107.icmon.actor.pokemon.Pikachu;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.play.engine.actor.Background;
import ch.epfl.cs107.play.engine.actor.Foreground;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
/**
 * Represents an in-game area named Shop. It sets up the area with specific actors like ICShopAssistant positioned
 * in the shop. Also, it introduces a Door which leads to Town from Shop, and it introduces the spawn point for the
 * player when they enter into the area.
 */

public class Shop extends ICMonArea {
    private final Door doorToTown = new Door(this, new DiscreteCoordinates(25, 19),"town", new DiscreteCoordinates(3, 1), new DiscreteCoordinates(4, 1));
    private final Pikachu pikachu = new Pikachu(this, Orientation.DOWN, new DiscreteCoordinates(1, 5), "pikachu", 0, 20);
    Latios latios = new Latios(this,Orientation.DOWN, new DiscreteCoordinates(5,6),"latios",2,30);
    private ICShopAssistant icShopAssistant = new ICShopAssistant(this, Orientation.DOWN, new DiscreteCoordinates(5, 5));

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(icShopAssistant);
        registerActor(doorToTown);
        registerActor(pikachu);
    }


    @Override
    public String getTitle() {
        return "shop";
    }


    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(25, 20);
    }
}
