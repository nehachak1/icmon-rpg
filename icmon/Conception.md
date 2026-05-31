# Changes made to project - differences from the instruction document

## Creation of SetPauseMenu
In ICMonPlayer, we are sending a message (SuspendWithEvent) with the FightEvent event as a parameter 
which is characterized by an ICMonFight that is going to stop all the active events and start up a 
fight. Then, it starts up all the events again. 

## Creation of Event Manager
We created an event manager class that has access to all the events that are taking place in the game.
It tracks what events are currently running (active events), what are the new events and what events
are complete. It combines the functionalities of RegisterEventAction and UnregisterEventAction - so
every time an event runs - both functions can take place simultaneously.

## Creation of GhostTown
Creation of a new Town like area - which can be accessed from Town left exit by the main player. This
town doesn't include any NPCs or collectables, as it serves as a "ghost town". It includes a banner
in the center of town which when interacted with tells the player to return back to the original "town".

## Creation of Bedroom for ICShopAssistant
Creation of an area in the area Town - a bed for the ICShopAssistant stationed there. 

## Creation of Pikachu - decorative Pokémon in Shop
Creation of a new NPC in Shop along with ICShopAssistant - a NPC that the main player can interact with
but can't be collected in the player's collection to fight battles.

## Creation of Charizard in GhostTown
Creation of a new NPC at the bottom of the map of GhostTown. This is a NPC that the main player can
interact with and collect in the player's collection to fight battles. 

## Addition of dialogue
When the main character wins a battle - they add the Pokémon to their collection. This will introduce
a new dialogue - the Pokémon has been added to your collection.

## Motorbike sprite 
When the main player is interacting with ground cells (walking on land) - it's animation has been changed
to a sprite that is riding a motorbike. We can turn on and off this motorbike sprite using the button b.