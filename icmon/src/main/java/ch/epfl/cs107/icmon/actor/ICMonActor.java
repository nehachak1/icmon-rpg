package ch.epfl.cs107.icmon.actor;

import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;
/**
 * Generic Actor Template - serves as a basis for default behaviours related to spatial
 */

public abstract class ICMonActor extends MovableAreaEntity {

    /**
     * Constructor for ICMonActor class
     * @param area = Area in which ICMonActor exists
     * @param orientation = Initial orientation of ICMonActor
     * @param position = Initial position of ICMonActor
     */
    public ICMonActor(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
    }
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates().jump(getOrientation().toVector()));
    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }
    @Override
    public boolean isCellInteractable() {
        return false;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
    @Override
    public void draw(Canvas canvas) {
    }
}
