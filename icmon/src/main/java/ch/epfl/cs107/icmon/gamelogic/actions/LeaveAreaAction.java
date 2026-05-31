package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.actor.ICMonActor;

/**
 * Encapsulates an action that enables an actor to leave the area it's currently in.It provides a way to create
 * and execute an action that triggers an actor to depart from its current area within the game's action system.
 */
public class LeaveAreaAction implements Action {
    private final ICMonActor actor;
    public LeaveAreaAction(ICMonActor actor) {
        this.actor = actor;
    }
    @Override
    public void perform() {
        actor.leaveArea();
    }
}
