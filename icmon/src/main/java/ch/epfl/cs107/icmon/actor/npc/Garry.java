package ch.epfl.cs107.icmon.actor.npc;

import ch.epfl.cs107.icmon.actor.pokemon.ICMonFightableActor;
import ch.epfl.cs107.icmon.actor.pokemon.Nidoqueen;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;


/**
 * Defines an interactable NPC named Garry which is hardcoded to fight using a Nidoqueen pokémon
 * allowing interactions and battle engagement with other ICMonActor instances.
 */

public class Garry extends NPCActor implements ICMonFightableActor {
    private final Nidoqueen nidoqueen; // the pokemon Garry fights with
    public Garry(Area owner, DiscreteCoordinates coordinates) {
        super(owner, Orientation.DOWN, coordinates, "actors/garry");
        nidoqueen = new Nidoqueen(owner, Orientation.DOWN, coordinates, "nidoqueen", 1, 9);
    }
    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor)v).interactWith(this, true); // important
    }
    public Pokemon getPokemon() {
        return nidoqueen;
    }
    @Override
    public void update(float deltaTime) {
    }
    @Override
    public boolean isDead() {
        return false;
    }
}
