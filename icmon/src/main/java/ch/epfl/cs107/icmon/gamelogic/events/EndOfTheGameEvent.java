package ch.epfl.cs107.icmon.gamelogic.events;


import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.play.engine.actor.Dialog;


/**
 EndOfGameEvent permet de gérer l’interaction entre le personnage et ICShopAssistant en mimant un dialogue émis par ICShopAssistant
 */
public class EndOfTheGameEvent extends ICMonEvent {


    private final Dialog icShopAssistantDialogue = new Dialog("end_of_game_event_interaction_with_icshopassistant");
    private final Dialog profOakDialogue = new Dialog("first_interaction_with_prof_oak");

    /**
     * Calling the main character to take part in the end of game event
     */
    public EndOfTheGameEvent(ICMonPlayer icMonplayer) {
        super(icMonplayer);
    }


    @Override
    public void update(float deltaTime) {
    }
    public void interactWith(ICShopAssistant assistant, boolean isCellInteraction) {
        if (isCellInteraction) {
            System.out.println("I heard that you were able to implement this step successfully. Congrats !");
            icMonPlayer.openDialog(icShopAssistantDialogue);
        }
    }
    /**
     * Checkpoint message that indicates that interaction with Professor Oak with player has ended
     */
    public void interactWith(ProfOak profOak, boolean isCellInteraction) {
        if (isCellInteraction) {
            icMonPlayer.openDialog(profOakDialogue);
        }
    }
}
