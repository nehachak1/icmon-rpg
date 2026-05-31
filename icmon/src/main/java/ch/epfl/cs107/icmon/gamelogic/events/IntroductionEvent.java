package ch.epfl.cs107.icmon.gamelogic.events;


import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.play.engine.actor.Dialog;

/**
 * Creates a welcome dialog when initialized and completes the event once the welcome dialog is finished,
 * providing an initial introduction to the game for the player character.
 */
public class IntroductionEvent extends ICMonEvent {
    private final Dialog welcomeDialog;
    private final ICMonPlayer player;

    /**
     * When player is intialized in the game - the welcome dialog is displayed
     * @param player main player who is initialized in the game
     */
    public IntroductionEvent(ICMonPlayer player) {
        super(player);
        this.player = player;
        welcomeDialog = new Dialog("welcome_to_icmon");
        player.openDialog(welcomeDialog);
    }
    @Override
    public void update(float deltaTime) {
        if (welcomeDialog.isCompleted()) {
            complete();
        }
    }
    @Override
    public void start() {
        super.start();
    }
}
