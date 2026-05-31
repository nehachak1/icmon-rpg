package ch.epfl.cs107.icmon.gamelogic.message;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

/**
 * Encapsulates a set of actions to manage the lifecycle of an event. It structures the execution of
 * various actions at different stages of the event's lifecycle within the game.
 */
public class SuspendWithEvent extends GamePlayMessage {
    private final ICMonEvent event;
    private final ICMon.ICMonEventManager manager;

    /**
     * Constructor for SuspendWithEvent
     * @param event event under consideration - to suspend
     * @param gameState checks if events are running or if events are paused, resumed, suspended etc.
     * @param manager access to controls on which events are active and/or complete
     */

    public SuspendWithEvent(ICMonEvent event, ICMon.ICMonGameState gameState, ICMon.ICMonEventManager manager) {
        super(gameState);
        this.event = event;
        this.manager = manager;
    }
    /**
     * It sets up the event, including pausing the game state, setting up the pause menu, registering the event with the manager,
     * and then triggers the event's start. Upon completion, it resumes the game state.
     */
    public void process(ICMon.ICMonGameState gameState) {
            event.onStart(new SuspendEventAction(gameState));
            event.onStart(new SetPauseMenu(gameState, event.getPauseMenu()));
            event.onStart(new RegisterEventAction(event, manager));
            event.onStart(new RequestPauseAction(gameState));
            // -------------------------------------------------- //
            event.onComplete(new ResumeEventAction(gameState));
            event.onComplete(new RequestResumeAction(gameState));
            event.start();
        }

    public ICMonEvent getEvent() {
        return event;
    }
}