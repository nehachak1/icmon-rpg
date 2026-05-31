package ch.epfl.cs107.icmon.gamelogic.message;

import ch.epfl.cs107.icmon.ICMon;
import java.util.ArrayList;
import java.util.List;

/**
 * This class processes gameplay messages directly without queuing.
 */
public class MessageBox {
    private ICMon.ICMonGameState icMonGameState;
    private List<GamePlayMessage> messagesToProcessLater = new ArrayList<>();

    public MessageBox(ICMon.ICMonGameState icMonGameState) {
        this.icMonGameState = icMonGameState;
    }

        // Instead of processing immediately, we add to a temporary list
    public void addMessage(GamePlayMessage message) {
        messagesToProcessLater.add(message);
    }

    /**
     * Processes all messages that have been queued up.
     * This should be called at the end of the game's update cycle.
     * Iterate over a copy of the list to avoid ConcurrentModificationException
     */
    public void ProcessMessage() {
        List<GamePlayMessage> messagesToProcessNow = new ArrayList<>(messagesToProcessLater);
        messagesToProcessLater.clear();

        for (GamePlayMessage message : messagesToProcessNow) {
            message.process(icMonGameState);
        }
    }
}