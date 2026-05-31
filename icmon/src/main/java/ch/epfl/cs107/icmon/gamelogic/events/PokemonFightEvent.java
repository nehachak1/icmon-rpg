package ch.epfl.cs107.icmon.gamelogic.events;

import  ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.pokemon.ICMonFightableActor;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFight;
import ch.epfl.cs107.play.engine.PauseMenu;

/**
 * Initiates a Pokémon battle between the player's Pokémon and another actor's Pokémon,
 * monitoring the fight's status and completing the event once the battle concludes.
 */
public class PokemonFightEvent extends ICMonEvent {
    private final ICMonPlayer player; // first actor in the battle
    private final ICMonFightableActor secondActor;  // other rival fighting the main player
    private final ICMonFight icMonFight; // calling a fight between player and second actor (rival)

    /**
     * Constructor for PokemonFightEvent
     * @param player main player that participates in the battle
     * @param secondActor other fightable Pokémon that participates in the battle
     */
    public PokemonFightEvent(ICMonPlayer player, ICMonFightableActor secondActor) {
        super(player);
        this.player = player;
        this.secondActor = secondActor;
        icMonFight = new ICMonFight(player.getPokemonCollection().get(0), (Pokemon) secondActor);
    }
    @Override
    public PauseMenu getPauseMenu() {
        return icMonFight;
    }
    @Override
    public void update(float deltaTime) {
        if (!(icMonFight.isRunning())) {
            complete();
        }
    }
}

