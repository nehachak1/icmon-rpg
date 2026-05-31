package ch.epfl.cs107.icmon.actor.npc;

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
/**
 * Represents an interactable NPC shop assistant that allows view interaction at all times and cell interactions (dialogues).
 * Its draw method provides a way for its appearance to render on the gameplay screen.
 */

public class ICShopAssistant extends NPCActor implements Interactable {
    public ICShopAssistant(Area owner, Orientation orientation, DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates, "actors/assistant");
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor)v).interactWith(this, true);
    }
}
