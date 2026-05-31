package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Actor;

/**
 * Encapsulate the action of registering an actor within a specific area.
 * When the perform() method is called, it executes the action of adding the given actor to the specified area.
 */
public class RegisterinAreaAction implements Action {
    private final Area area; // intialize the area where the actor needs to be in
    private final Actor actor; // initalize the actor that needs to be placed in the area
    @Override
    public void perform() {
        area.registerActor(actor);
    }
    public RegisterinAreaAction(Area area, Actor actor) {
       this.actor = actor;
       this.area = area;
    }
}
