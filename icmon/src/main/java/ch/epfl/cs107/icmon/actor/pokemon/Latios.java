package ch.epfl.cs107.icmon.actor.pokemon;
import ch.epfl.cs107.icmon.gamelogic.actions.AttackAction;
import ch.epfl.cs107.icmon.gamelogic.actions.RunAwayAction;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import java.util.ArrayList;

/**
 * Description of another Pokémon character named Latios - initialized and can be called into battle if needed
 */
public class Latios extends Pokemon {
        private final ArrayList<ICMonFightAction> actions;
    /**
     * Constructor for Latios class
     * @param area =  Area in which Pokémon exists
     * @param orientation = Initial orientation of the Pokémon
     * @param position = Initial coordinates of the Pokémon
     * @param namePokemon = name of the Pokémon being created
     * @param inflictedDamage = damage to hp caused by other Pokémon
     * @param max_hp = maximum health the Pokémon can have
     */
    public Latios(Area area, Orientation orientation, DiscreteCoordinates position, String namePokemon, int inflictedDamage, int max_hp) {
        super(area, orientation, position, namePokemon, inflictedDamage, max_hp);
        actions = new ArrayList<>();
        actions.add(new RunAwayAction());
        actions.add(new AttackAction());
    }

    @Override
    public ArrayList<ICMonFightAction> getActions() {
        return actions;
    }
}