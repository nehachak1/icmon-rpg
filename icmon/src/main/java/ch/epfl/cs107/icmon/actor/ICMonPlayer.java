package ch.epfl.cs107.icmon.actor;

import ch.epfl.cs107.icmon.ICMon;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.NPCActor;
import ch.epfl.cs107.icmon.actor.pokemon.*;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.icmon.gamelogic.actions.LeaveAreaAction;
import ch.epfl.cs107.icmon.gamelogic.events.ICMonEvent;
import ch.epfl.cs107.icmon.gamelogic.events.PokemonFightEvent;
import ch.epfl.cs107.icmon.gamelogic.message.*;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Button;
import ch.epfl.cs107.play.window.Canvas;
import ch.epfl.cs107.play.window.Keyboard;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a player entity in the game that implements functionalites related to player's interactions,
 * movements, dialogues, and Pokémon collection.
 */
public class ICMonPlayer extends ICMonActor implements Interactor, Interactable {

    /** ??? */
    private static int moveDuration = 8; //time it takes for the player to move between each cell
    private static int animationDuration = 8; // time it takes for the player's graphic animations to change
    private final ICMon.ICMonGameState icmongamestate; //allows ICMonPlayer to access functionalites of ICMonGameState
    private boolean inDialogue = false; // checks if the player is currently conversing with another NPC
    private Dialog currentDialog; // the dialog the player could be experiencing at the moment
    private List<Pokemon> pokemonCollection; // collection of the Pokémon the player has
    private final ICMon.ICMonEventManager eventManager; //allows ICMonPlayer to access all the events that are taking place
    private final Keyboard keyboard;
    private final Dialog receivePokemon = new Dialog("receive_pokemon");
    /**
     * ground move = special animation and properties of the player when on land
     * water move = special animation and properites of the player when in water
     */
    OrientedAnimation groundMove = new OrientedAnimation("actors/player", animationDuration /2, getOrientation(), ICMonPlayer.this); // can be a motorbike one or the default one (used by interactwith)
    private boolean isReset = false; // used by interactWith

    OrientedAnimation defaultGroundMove = new OrientedAnimation("actors/player", animationDuration /2, getOrientation(), ICMonPlayer.this);
    OrientedAnimation waterMove = new OrientedAnimation("actors/player_water" , animationDuration /2, getOrientation(), this);
    OrientedAnimation motorbikeMove = new OrientedAnimation("actors/player_motorbike" , animationDuration /2, getOrientation(), this);

    OrientedAnimation currentMovingAnimation;

    /**
     * Constructor for ICMonPlayer class
     * @param owner = Area in which ICMonPlayer exists
     * @param orientation = Initial orientation of ICMonPlayer
     * @param coordinates = Initial coordinates of ICMonPLayer
     * @param icmongamestate = checks if events are running or if events are paused, resumed, suspended etc.
     * @param manager = manages what events are running and/or completed
     */
    public ICMonPlayer(Area owner, Orientation orientation, DiscreteCoordinates coordinates, ICMon.ICMonGameState icmongamestate, ICMon.ICMonEventManager manager) {
        super(owner, orientation, coordinates);
        this.icmongamestate = icmongamestate;
        this.eventManager = manager;
        this.keyboard = getOwnerArea().getKeyboard();
        currentMovingAnimation = new OrientedAnimation("actors/player", 8/2, Orientation.DOWN, ICMonPlayer.this);
        pokemonCollection = new ArrayList<>();
        Pokemon bulbizarre = new Bulbizarre(owner, orientation, coordinates, "bulbizarre", 3,30);
        Pokemon latios = new Latios(owner, orientation, coordinates, "latios", 2,30);
        Pokemon nidoqueen = new Nidoqueen(owner, orientation, coordinates, "nidoqueen",1,30);
        receivePokemon(bulbizarre);
        receivePokemon(latios);
        receivePokemon(nidoqueen);
        resetMotion();
    }

    /**
     * Allows the collected Pokémon to be added to the player's collection
     * @param pokemon = collectible item - used to fight battles with
     */
    public void receivePokemon(Pokemon pokemon) {pokemonCollection.add(pokemon);
    }
    /**
     * Encapsulates the logic to initiate a battle event, handle an opponent's potential disappearance
     * after the battle, and communicate with the game state to manage or resolve the battle within the game.
     * @param fightableActor = actor that can participate in a fight battle with the main character
     */
    public void fight(ICMonFightableActor fightableActor) {
        pokemonCollection.get(0).sethp(30);
        ICMonEvent fightEvent;
        if (fightableActor instanceof NPCActor) {
            fightEvent = new PokemonFightEvent(this, ((Garry) fightableActor).getPokemon());
        }else {
            fightEvent = new PokemonFightEvent(this, fightableActor);
        }
        GamePlayMessage message = new SuspendWithEvent(fightEvent, icmongamestate, eventManager);
        fightEvent.onComplete(new LeaveAreaAction((ICMonActor) fightableActor));
        icmongamestate.SendMessage(message);
        if (fightableActor instanceof Pokemon) {
            pokemonCollection.add((Pokemon) fightableActor);
            openDialog(receivePokemon);
        }
    };

    /**
     * Defeated Pokémon gets added to the player's collection of Pokémon
     */
    public List<Pokemon> getPokemonCollection() {
        return pokemonCollection;
    }

    /**
     * Class that shows how to handle interactions of all interactable items (ball, pokémon, door, NPCs)
     */
    private class ICMonPlayerInteractionHandler implements ICMonInteractionVisitor {


        @Override
        public void interactWith(ICMonBehavior.ICMonCell cell, boolean isCellInteraction) {
            if (isCellInteraction) {
                ICMonBehavior.AllowedWalkingType walkingType = cell.type.isWalkable;
                if (walkingType == ICMonBehavior.AllowedWalkingType.SURF) {
                        currentMovingAnimation = waterMove;
                        moveDuration = 12;
                        animationDuration = 12;
                        isReset = false;
                } else if (walkingType == ICMonBehavior.AllowedWalkingType.FEET) {
                    currentMovingAnimation = groundMove;
                    if (keyboard.get(Keyboard.B).isPressed()) {
                        if (!isReset) {
                            groundMove = motorbikeMove; // This allows to switch to the motorbike animation
                            moveDuration = 3;
                            animationDuration = 3;
                            isReset = true;
                        } else {
                            groundMove = defaultGroundMove;
                            moveDuration = 8;
                            animationDuration = 8;
                            isReset = false;
                        }
                    }
                }
            }
        }
        @Override
        public void interactWith(ICBall ball, boolean isCellInteraction) {
            if (wantsViewInteraction()) {
                ball.collect();
            }
        }
        @Override
        public void interactWith(Door door, boolean isCellInteraction) {
            if (isCellInteraction) {
                PassDoorMessage message = new PassDoorMessage(door.getDestinationArea(), door.getDestinationCoords(), icmongamestate);
                icmongamestate.SendMessage(message);
            }
        }
        @Override
        public void interactWith(Pokemon pokemon, boolean isCellInteraction) {
            if (isCellInteraction) {
                fight(pokemon);
            }
        }
    }

    public void openDialog(Dialog dialog) {
        currentDialog = dialog;
        inDialogue = true;
    }


    @Override
    public void update(float deltaTime) {
        if (currentDialog == null) {
            moveIfPressed(Orientation.LEFT, keyboard.get(Keyboard.LEFT));
            moveIfPressed(Orientation.UP, keyboard.get(Keyboard.UP));
            moveIfPressed(Orientation.RIGHT, keyboard.get(Keyboard.RIGHT));
            moveIfPressed(Orientation.DOWN, keyboard.get(Keyboard.DOWN));
        }
        if (keyboard.get(Keyboard.SPACE).isPressed()) {
                if (currentDialog != null) {
                    currentDialog.update(deltaTime);
                        if (currentDialog.isCompleted()) {
                            currentDialog = null;
                        }
                }
        }
            if (isDisplacementOccurs()) {
                currentMovingAnimation.update(deltaTime);
            } else {
                currentMovingAnimation.reset();
            }
        super.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        currentMovingAnimation.draw(canvas);
        if (inDialogue && currentDialog != null) {
            currentDialog.draw(canvas);
        }
    }

    @Override
    public boolean takeCellSpace() {
        return true;
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        Keyboard keyboard = getOwnerArea().getKeyboard();
        Button l = keyboard.get(Keyboard.L);
        return l.isPressed();
    }

    private final ICMonPlayerInteractionHandler handler = new ICMonPlayerInteractionHandler();

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction); // ICMonPlayerHandler qui prend en charge les intéractions
        icmongamestate.acceptInteraction(other, isCellInteraction); // ICMonGameState qui prend en charge l’interaction entre l'interactable et le personnage
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * Orientate and move this player in the given orientation if the given button is down
     * @param orientation (Orientation): given orientation, not null
     * @param b           (Button): button corresponding to the given orientation, not null
     */
    private void moveIfPressed(Orientation orientation, Button b) {
        if (b.isDown()) {
            if (!isDisplacementOccurs()) {
                orientate(orientation);
                currentMovingAnimation.orientate(orientation);
                move(moveDuration);
            }
        }
    }

    /**
     * Leave an area by unregistering this player
     */
    @Override
    public void leaveArea() {
        getOwnerArea().unregisterActor(this);
    }

    /**
     * Handles the actions required when an actor enters a new area in the game
     * Actions: registering the actor in the new area, resets the motion of the actor in the new area
     * @param area     (Area): initial area, not null
     * @param position (DiscreteCoordinates): initial position, not null
     */

    public void enterArea(Area area, DiscreteCoordinates position) {
        area.registerActor(this);
        area.setViewCandidate(this);
        setOwnerArea(area);
        setCurrentPosition(position.toVector());
        resetMotion();
    }

    /**
     * Centers the camera on the player
     */
    public void centerCamera() {
        getOwnerArea().setViewCandidate(this);
    }

}