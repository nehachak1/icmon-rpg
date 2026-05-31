package ch.epfl.cs107.icmon.actor.pokemon;

import ch.epfl.cs107.icmon.actor.ICMonActor;
import ch.epfl.cs107.icmon.gamelogic.fights.ICMonFightAction;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;
import java.util.List;

/**
 * Represents a basic structure for all the different Pokémon in the game. It sets up the Pokémon with the given attributes
 * like name, sprite, inflicted damage, and maximum hit points.
 */

public abstract class Pokemon extends ICMonActor implements ICMonFightableActor {
    private final String namePokemon; // name of the Pokémon being created
    private int hp; // health points of the Pokémon throughout the game
    public final int max_hp; // maximum health the Pokémon can have
    protected RPGSprite sprite; // general sprite that is being used to create the Pokémon
    private final int inflictedDamage; // damage to hp caused by other Pokémon
    private boolean isDead = false; // check if main character is dead or not
    private final PokemonProperties pokemonProperties = new PokemonProperties(); // properties of Pokémon - name,sprite, inflicted damage, max hp
    private List<ICMonFightAction> actions; //list of all actions of the Pokémon under consideration
    /**
     * Constructor for Pokémon class
     * @param area =  Area in which Pokémon exists
     * @param orientation = Initial orientation of the Pokémon
     * @param position = Initial coordinates of the Pokémon
     * @param namePokemon = name of the Pokémon being created
     * @param inflictedDamage = damage to hp caused by other Pokémon
     * @param max_hp = maximum health the Pokémon can have
     */
    public Pokemon(Area area, Orientation orientation, DiscreteCoordinates position, String namePokemon, int inflictedDamage, int max_hp) {
        super(area, orientation, position);
        this.namePokemon = namePokemon;
        this.sprite = new RPGSprite("pokemon/" + namePokemon, 1, 1, this);
        this.inflictedDamage = inflictedDamage;
        this.max_hp = max_hp;
        this.hp = max_hp;
    }
    @Override
    public boolean takeCellSpace() {
        return false;
    }
    @Override
    public boolean isCellInteractable() {
        return true;
    }
    @Override
    public boolean isViewInteractable() {
        return false;
    }
    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor)v).interactWith(this, true);
    }
    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return super.getCurrentCells();
    }
    @Override
    public void draw(Canvas c) {sprite.draw(c);}
    public PokemonProperties properties() {
        return pokemonProperties;
    }
    public List<ICMonFightAction> getActions() {
        return actions;
    }
    public final class PokemonProperties {
        public String name(){
            return namePokemon;
        }

        public float hp(){
            return hp;
        }

        public float maxHp(){
            return max_hp;
        }

        public int damage(){
            return inflictedDamage;
        }

    }
    public void sethp(int hp) {
        this.hp = hp;
    }
    public int gethp() {
        return hp;
    }
    @Override
    public boolean isDead() {
        if (hp <= 0) {
        return !isDead;
        }
        else return isDead;
    }
}