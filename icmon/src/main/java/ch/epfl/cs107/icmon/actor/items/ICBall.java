package ch.epfl.cs107.icmon.actor.items;

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;
/**
 * Defines ICBall - a ball item that is an interactable item in the game. It allows view interaction and prints
 * the ball on the screen when the ball is not collected. Also, it allows for cell interaction - which
 * allows the ball to be collected.
 */

public class ICBall extends ICMonItem {
    @Override
    public boolean isViewInteractable() {
        return true;
    }
    @Override
    public void draw(Canvas canvas){
        if(!isCollected()){
            itemSprite.draw(canvas);
        }
    }
    /**
     * Constructor for ICBall class
     * @param area = Area in which the ball exists
     * @param orientation = Initial orientation of the ball
     * @param position = Initial coordinates of the ball
     * @param spriteName = Name of the sprite used to represent the ball
     */
    public ICBall(Area area, Orientation orientation, DiscreteCoordinates position, String spriteName) {
        super(area, orientation, position, spriteName);
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
}
