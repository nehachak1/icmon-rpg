package ch.epfl.cs107.icmon.actor.npc;

import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.window.Canvas;
/**
 * This serves as a base class for all the NPC characters introduced in the game. Implementing from Interactable
 * allows for cell space occupation and accepting area interactions.
 */
public class NPCActor extends ICMonActor implements Interactable {
    protected RPGSprite sprite; // general sprite customized to each NPC actor treated in this class
    /**
     * Constructor for NPCActor class
     * @param owner = Area in which a general NPC actor exists
     * @param orientation = Initial orientation of the general NPC actor
     * @param coordinates = Initial coordinates of the general NPC actor
     * @param sprite_name = The name of the sprite used to represent the general NPC actor
     */
    public NPCActor(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String sprite_name) {
        super(owner, orientation, coordinates);
        this.sprite = new RPGSprite(sprite_name, 1, 1.3125f, this, new RegionOfInterest(0, 0, 16, 21));
    }
    @Override
    public void draw(Canvas canvas) {
        sprite.draw(canvas);
}
    @Override
    public boolean takeCellSpace() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {     return true;  }
}
