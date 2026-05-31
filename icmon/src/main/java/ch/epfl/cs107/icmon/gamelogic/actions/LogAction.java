package ch.epfl.cs107.icmon.gamelogic.actions;

/**
 * Provides a way to create an action that logs or displays a specific message when performed.
 */
public class LogAction implements Action {
    private final String message;

    /**
     * Registers the message that needs to be printed into the action
     * @param message String - the message that needs to be printed
     */
    public LogAction(String message) {
        this.message = message;
    }

    @Override
    public void perform() {
        System.out.println(message);
    }
}
