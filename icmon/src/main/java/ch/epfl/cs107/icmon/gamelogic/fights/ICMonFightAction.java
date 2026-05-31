package ch.epfl.cs107.icmon.gamelogic.fights;

import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;

/**
 * Returns the action name and executes the action under consideration in a fight
 */
public interface ICMonFightAction {

    String name(); // return Action Name

    boolean executeAction(Pokemon target); // Executing the action on the pokémon (opponent)
}
