package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Encapsulates the action of attempting to escape or run away from a fight within the game.
 */
public class RunAwayAction implements ICMonFightAction {
    @Override
    public String name() {
        return "Run away";
    }

    @Override
    public boolean executeAction(Pokemon target) {
        return false;
    }
}
