package ch.epfl.cs107.icmon.actor.npc;


import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;


/**
 * Defines an NPC character the character Professor Oak within the game - allowing for interactions
 * with the main character.
 */
public class ProfOak extends NPCActor implements Interactable {
    /**
     * Constructor for Professor Oak Class
     * @param owner = Area in which Professor Oak exists
     * @param orientation = Initial orientation of Professor Oak
     * @param coordinates = Initial coordinates of Professor Oak
     */
    public ProfOak(Area owner, Orientation orientation,DiscreteCoordinates coordinates) {
        super(owner, orientation, coordinates, "actors/prof-oak");
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor)v).interactWith(this, true); // important
    }
    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }
}
