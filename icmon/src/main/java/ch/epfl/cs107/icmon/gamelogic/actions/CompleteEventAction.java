package ch.epfl.cs107.icmon.gamelogic.actions;


import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

/**
 * Provides a way to create and execute an action to finalize or mark an event as completed
 * within the game's event system.
 */
public class CompleteEventAction implements Action {
    private final ICMonEvent eventToComplete; // shows which event needs to be completed.

    public CompleteEventAction(ICMonEvent eventToComplete) {
        this.eventToComplete = eventToComplete;
    }

    @Override
    public void perform() {
        eventToComplete.complete();
    }
}
