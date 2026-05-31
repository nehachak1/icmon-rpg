package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;

/**
 * Encapsulates an action to trigger the start of a particular event - depending on the event implemented.
 */
public class StartEventAction implements Action {
        private final ICMonEvent eventToStart; // event under consideration

    /**
     * Register the event for it to begin
     * @param eventToStart event under consideration
     */
        public StartEventAction(ICMonEvent eventToStart) {
            this.eventToStart = eventToStart;
        }
        @Override
        public void perform() {
            eventToStart.start();
        }
    }


