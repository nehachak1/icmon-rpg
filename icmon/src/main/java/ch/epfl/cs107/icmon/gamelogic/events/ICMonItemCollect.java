package ch.epfl.cs107.icmon.gamelogic.events;

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.items.ICMonItem;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.play.engine.actor.Dialog;

/**
 * Manages interactions between the player character (ICMonPlayer) and various entities like the IC Shop Assistant,
 * a ball, and Professor Oak. It monitors the collection status of a specific item and completes the event
 * when that item is collected.
 */
public class ICMonItemCollect extends ICMonEvent {
    private final ICMonItem collectedItem; // the item collected by the player
    private final Dialog icShopAssistantDialogue = new Dialog("collect_item_event_interaction_with_icshopassistant");
    private final Dialog profOakDialogue = new Dialog("first_interaction_with_prof_oak");

    /**
     * Interaction with ICShopAssistant who helps to find the ball that needs to be collected
     */
    public void interactWith(ICShopAssistant assistant, boolean isCellInteraction) {
        if (isCellInteraction) {
            System.out.println("Look for the ICBall (Hint: it's in the water)");
            icMonPlayer.openDialog(icShopAssistantDialogue);
        }
    }

    /**
     * Checkpoint to see if ball has been collected by player
     */
    public void interactWith(ICBall ball, boolean isCellInteraction) {
        System.out.println("Player is interacting with Ball");
    }

    /**
     * Adds item to collected items of the player
     */
    public ICMonItemCollect(ICMonItem item, ICMonPlayer player) {
        super(player);
        this.collectedItem = item;
    }

    /**
     * Interaction between Professor Oak and the player
     */
    public void interactWith(ProfOak profOak, boolean isCellInteraction) {
        if (isCellInteraction) {
            icMonPlayer.openDialog(profOakDialogue);
        }
    }
    @Override
    public void update(float deltaTime) {
        if (collectedItem.isCollected()) {
            complete();
        }
    }
}