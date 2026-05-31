package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;


/**
 * Allows actions within a game or application to register events in an event manager. It either registers the event
 * directly in the event manager or provides a way to manage active events within a list separately.
 */
public class RegisterEventAction implements Action {
    private final ICMon.ICMonEventManager eventManager; //calling functionalites to eventManager
    private final ICMonEvent event; // calling the specific event that takes place

    /**
     * Registering the event in eventManager to manage how the events are running - if active or complete
     */
    public RegisterEventAction(ICMonEvent event, ICMon.ICMonEventManager eventManager) {
        this.event = event;
        this.eventManager = eventManager;
    }
    @Override
    public void perform() {
        eventManager.RegisterEventAction(event);
    }
}

