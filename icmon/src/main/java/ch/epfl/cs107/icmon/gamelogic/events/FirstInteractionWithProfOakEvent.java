package ch.epfl.cs107.icmon.gamelogic.events;


import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.play.engine.actor.Dialog;

/**
 * Manages the behavior when the player interacts with ProfOak for the first time in the game.
 * Opens dialogs based on the interaction with ProfOak and an ICShopAssistant, providing information or
 * initiating conversations with these characters.
 */

public class FirstInteractionWithProfOakEvent extends ICMonEvent {
    private final Dialog profOakDialogue = new Dialog("first_interaction_with_prof_oak");
    private final Dialog assistantDialog = new Dialog("first_interaction_with_oak_event_icshopassistant");
    private ICMonPlayer icMonPlayer;

    /**
     * Ensuring that Professor Oak interacts with player
     * @param player main player that interacts with Prof Oak in a dialogue
     */
    public FirstInteractionWithProfOakEvent(ICMonPlayer player) {
        super(player);
        this.icMonPlayer = player;
    }
    @Override
    public void interactWith(ICShopAssistant assistant, boolean isCellInteraction) {
        if (isCellInteraction) {
            icMonPlayer.openDialog(assistantDialog);
        }
    }
    @Override
    public void interactWith(ProfOak profOak, boolean isCellInteraction) {
        if (isCellInteraction) {
                icMonPlayer.openDialog(profOakDialogue);
            }
    }

    /**
     * Checks for the completion of the ProfOak dialog and marks the event as completed when finished.
     */
    @Override
    public void update(float deltaTime) {
        if (profOakDialogue.isCompleted()) {
            complete();
        }
    }
    @Override
    public void start() {
        super.start();
    }

}
