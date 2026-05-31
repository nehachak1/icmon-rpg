package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;


/**
 * Provides a way to execute an action that removes or unregisters a specific event from the ICMonEventManager
 * allowing for dynamic management of events during the game.
 */
public class UnregisterEventAction implements Action {
    private final ICMon.ICMonEventManager eventManager;
    private final ICMonEvent event;

    /**
     * Unregister the event under consideration from the gameplay
     * @param event event under consideration
     * @param eventManager removes event from the list of active events
     */
    public UnregisterEventAction(ICMonEvent event, ICMon.ICMonEventManager eventManager) {
        this.event = event;
        this.eventManager = eventManager;
    }
    @Override
    public void perform() {
        eventManager.UnregisterEventAction(event);
    }
}
