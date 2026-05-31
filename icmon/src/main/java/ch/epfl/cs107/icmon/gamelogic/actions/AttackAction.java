package ch.epfl.cs107.icmon.gamelogic.actions;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;

/**
 * It represents a specific type of fight action, which is an attack action that Pokémon
 * can perform during battles in the game. It verifies whether the target Pokémon has HP
 * remaining to continue the fight or not.
 */
public class AttackAction implements ICMonFightAction {
    @Override
    public String name() {
        return "Attack";
    }

    @Override
    public boolean executeAction(Pokemon target) {
        return target.gethp() > 0;
    }
}
