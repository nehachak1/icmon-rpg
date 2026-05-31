package ch.epfl.cs107.icmon.handler;

import ch.epfl.cs107.icmon.actor.Door;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.actor.npc.Garry;
import ch.epfl.cs107.icmon.actor.npc.ICShopAssistant;
import ch.epfl.cs107.icmon.actor.npc.ProfOak;
import ch.epfl.cs107.icmon.actor.pokemon.Pokemon;
import ch.epfl.cs107.icmon.area.ICMonBehavior;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;

/**
 * Handless all the interactions of the player with diferent interactables like NPCs and items
 */
public interface ICMonInteractionVisitor extends AreaInteractionVisitor {

    default void interactWith(ICMonBehavior.ICMonCell cell, boolean isCellInteraction) {
        // Default implementation: do nothing
    }
    default void interactWith(ICShopAssistant assistant, boolean isCellInteraction) {
        // Default implementation: do nothing   
    }

    default void interactWith(ICBall ball, boolean isCellInteraction) {
        // Default implementation: do nothing
    }
    default void interactWith(Door door, boolean isCellInteraction) {
        // Default implementation: do nothing
    }
    default void interactWith(Pokemon pokemon, boolean isCellInteraction) {
        // Default implementation: do nothing
    }
    default void interactWith(ProfOak oak, boolean isCellInteraction) {
        // Default implementation: do nothing
    }
    default void interactWith(Garry garry, boolean isCellInteraction) {
        // Default implementation: do nothing
    }


}