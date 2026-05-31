package ch.epfl.cs107.icmon.gamelogic.events;


import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.gamelogic.actions.*;

/**
 * Establishes a linked sequence of events where each event triggers the next one in the chain upon completion.
 * Manages event registration, starting, and unregistering actions, ensuring the execution of a series of
 * events in a chained manner.
 */

public class ICMonChainedEvent extends ICMonEvent {
    private final ICMonEvent[] chain; // list that contains the sequenced events

    /**
     * Constructor for ICMonChainedEvent class.
     * @param player main player that takes part in all events
     * @param manager class that manages all the events that are running and/or completed
     * @param initialEvent first event that takes place
     * @param chain contains all the sequenced order of events
     */
    public ICMonChainedEvent(ICMonPlayer player, ICMon.ICMonEventManager manager, ICMonEvent initialEvent, ICMonEvent... chain) {
        super(player);
        this.chain = chain;
        onStart(new RegisterEventAction(initialEvent, manager));
        onStart(new StartEventAction(initialEvent));

        initialEvent.onComplete(new RegisterEventAction(chain[0], manager));
        initialEvent.onComplete(new StartEventAction(chain[0]));
        initialEvent.onComplete(new UnregisterEventAction(initialEvent, manager));


        for (int i = 0; i < chain.length - 1; i++) {
            ICMonEvent current = chain[i];
            ICMonEvent next = chain[i + 1];
            current.onComplete(new RegisterEventAction(next, manager));
            current.onComplete(new StartEventAction(next));
            current.onComplete(new UnregisterEventAction(current, manager));
        }
        chain[chain.length - 1].onComplete(new UnregisterEventAction(chain[chain.length - 1], manager));
        chain[chain.length - 1].onComplete(new CompleteEventAction(this));
    }

    @Override
    public void update(float deltaTime) {
    }
}

