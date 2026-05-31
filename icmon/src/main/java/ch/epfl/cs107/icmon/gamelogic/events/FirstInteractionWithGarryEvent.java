package ch.epfl.cs107.icmon.gamelogic.events;


import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.Garry;

/**
 * Manages the behavior when the player interacts with the character "Garry" for the first time.
 * It triggers a fight between the player and Garry when they interact on the same cell or location in the game world.
 */
public class FirstInteractionWithGarryEvent extends ICMonEvent {
    private final ICMonPlayer player;

    /**
     * Ensuring that Garry interacts with player
     * @param player main player that interacts with Garry in a fight
     */
    public FirstInteractionWithGarryEvent(ICMonPlayer player) {
        super(player);
        this.player = player;
    }


    @Override
    public void update(float deltaTime) {

    }
    /**
     *
     * Interaction that takes place of ICMonPlayer and Garry - a fight between them
     */
    public void interactWith(Garry garry, boolean isCellInteraction) {
        if (isCellInteraction) {
            player.fight(garry);
            complete();
        }
    }


}
