package ch.epfl.cs107.icmon;

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.actor.items.ICBall;
import ch.epfl.cs107.icmon.area.maps.*;
import ch.epfl.cs107.icmon.gamelogic.events.*;
import ch.epfl.cs107.icmon.gamelogic.message.GamePlayMessage;
import ch.epfl.cs107.icmon.area.ICMonArea;
import ch.epfl.cs107.icmon.gamelogic.actions.*;
import ch.epfl.cs107.icmon.gamelogic.message.MessageBox;
import ch.epfl.cs107.play.areagame.AreaGame;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Keyboard;
import ch.epfl.cs107.play.window.Window;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Encapsulates the game's core functionalities, including managing the game's state, areas,
 * player interactions, and events, providing a structure for game logic and flow.
 */
public class ICMon extends AreaGame {
    public final static float CAMERA_SCALE_FACTOR = 13.f;
    private static final int THIRD_INDEX = 3;
    private final String[] areas = {"town", "lab", "arena", "house", "shop", "graveltown", "bedroom"}; // list of all the areas in the game
    private ICMonPlayer player;
    private int areaIndex;
    private final List<Area> areasList = new ArrayList<>();
    private final List<ICMonEvent> activeEvents = new ArrayList<>(); //events that are currently running
    private List<ICMonEvent> completedEvent = new ArrayList<>(); // events that are over
    private List<ICMonEvent> newEvents = new ArrayList<>(); // events that have just begun
    private ICMonGameState icMonGameState = new ICMonGameState();
    private ICMonEventManager eventManager = new ICMonEventManager();
    private MessageBox messageBox = new MessageBox(icMonGameState);
    private void createAreas() {
        Collections.addAll(areasList, new Town(), new Lab(), new Arena(), new House(), new Shop(), new GhostTown(),new Bedroom());
        for (Area area : areasList) {
            addArea(area);
        }
//        addArea(new Town());
//        addArea(new Lab());
//        addArea(new Arena());
//        addArea(new House());
//        addArea(new Shop());
    }
    @Override
    public boolean begin(Window window, FileSystem fileSystem) {

        if (super.begin(window, fileSystem)) {
            createAreas();
            areaIndex = THIRD_INDEX;
            initArea(areas[areaIndex]);
//            Garry garry = new Garry(getCurrentArea(), new DiscreteCoordinates(1,3));
//            ProfOak profOak = new ProfOak(getCurrentArea(),Orientation.DOWN, new DiscreteCoordinates(11, 17));


//            FirstInteractionWithProfOakEvent profOakEvent = new FirstInteractionWithProfOakEvent(player);


//           endOfTheGameEvent = new EndOfTheGameEvent(player);



//            endOfTheGameEvent.onStart(new RegisterEventAction(endOfTheGameEvent, eventManager));
//
//            endOfTheGameEvent.onComplete(new UnregisterEventAction(endOfTheGameEvent, eventManager));

//            endOfTheGameEvent.onComplete(new LogAction("End of the Game (onComplete)"));
//            endOfTheGameEvent.onComplete(new UnregisterEventAction(endOfTheGameEvent, completedEvent));

//            eventCollectItem.onStart(new RegisterEventAction(eventCollectItem, eventManager));
//            eventCollectItem.onStart(new LogAction("ICMonItemCollect started !")); // CE QUI SE PASSE LORSQUE eventCollectItem START
//            eventCollectItem.onStart(new RegisterinAreaAction(getCurrentArea(), icBall));

//            eventCollectItem.onStart(new RegisterinAreaAction(getCurrentArea(), garry));
//            eventCollectItem.start();
//            eventCollectItem.onComplete(new LogAction("ICMonItemCollect completed !")); // CE QUI SE PASSE LORSQUE eventCollectItem COMPLETE
//            eventCollectItem.onComplete(new UnregisterEventAction(eventCollectItem, eventManager));
//            eventCollectItem.onComplete(new StartEventAction(endOfTheGameEvent));

            events();

//            registerEvent(endOfTheGameEvent);
//            registerEvent(eventCollectItem);

//            addActionToEvent(new RegisterinAreaAction(getCurrentArea(), icShopAssistant), startedEvent);
//            addActionToEvent(new RegisterinAreaAction(getCurrentArea(), icBall), startedEvent);
            return true;

        }
        return false;
    }
    /**
     * Sets up all the events taking place in the game and sets up the sequence the events will run in with a chained event
     */
    public void events() {
        ICBall icBall = new ICBall(areasList.get(0), Orientation.DOWN, new DiscreteCoordinates(6, 6), "items/icball");
        ICMonEvent introductionEvent = new IntroductionEvent(player);
        ICMonEvent firstInteractionWithProfOakEvent = new FirstInteractionWithProfOakEvent(player);
        ICMonEvent eventCollectItem = new ICMonItemCollect(icBall, player);
        ICMonEvent firstInteractionWithGarryEvent = new FirstInteractionWithGarryEvent(player);
        ICMonEvent endOfTheGameEvent = new EndOfTheGameEvent(player);
        eventCollectItem.onStart(new RegisterinAreaAction(areasList.get(0), icBall));
        ICMonEvent chainedEvent = new ICMonChainedEvent(player,eventManager, introductionEvent, firstInteractionWithProfOakEvent, eventCollectItem, firstInteractionWithGarryEvent, endOfTheGameEvent);
        chainedEvent.start();
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        Keyboard keyboard = getCurrentArea().getKeyboard();
        if (keyboard.get(Keyboard.R).isDown()) {
            begin(getWindow(), getFileSystem());
        }

        activeEvents.addAll(newEvents);
        activeEvents.removeAll(completedEvent);
        newEvents.clear(); // Clear list between every update
        completedEvent.clear();
        for (ICMonEvent event : activeEvents) {
            event.update(deltaTime);
        }

        messageBox.ProcessMessage();
    }
    @Override
    public String getTitle() {
        return "ICMon";
    }

    private void initArea(String areaKey) {
        ICMonArea area = (ICMonArea) setCurrentArea(areaKey, true);
        DiscreteCoordinates coords = area.getPlayerSpawnPosition();
        player = new ICMonPlayer(area, Orientation.DOWN, coords, this.icMonGameState, this.eventManager);
        player.enterArea(area, coords);
        player.centerCamera();
    }

    /**
     * Allows for player to switch from area to another gaining the properties of the new area
     */
    private void switchArea() {
        player.leaveArea();
        areaIndex = (areaIndex == 0) ? 1 : 0;
        ICMonArea currentArea = (ICMonArea) setCurrentArea(areas[areaIndex], false);
        player.enterArea(currentArea, currentArea.getPlayerSpawnPosition());
        player.centerCamera();
    }

    public class ICMonGameState {
    public ICMonGameState() {}
        public void acceptInteraction(Interactable interactable, boolean isCellInteraction) {
            for(var event : ICMon.this.activeEvents) {
                interactable.acceptInteraction(event, isCellInteraction);
            }
        }
        public void SendMessage(GamePlayMessage message) {
        messageBox.addMessage(message);
        }

    public void requestPause() {
        ICMon.this.requestPause();
    }
    public void requestResume() {
        ICMon.this.requestResume();
    }
    public PauseMenu setPauseMenu(PauseMenu menu) {
        return ICMon.this.setPauseMenu(menu);
    }
        public void switchArea(String destinationArea, DiscreteCoordinates destinationCoords) {
            player.leaveArea();
            ICMonArea currentArea = (ICMonArea) setCurrentArea(destinationArea, false);
            player.enterArea(currentArea, destinationCoords);
        }
        public void suspendAllEvents() {
        for (ICMonEvent event : activeEvents) {
                event.suspend();
            }
        }
        public void resumeAllEvents() {
        for (ICMonEvent event : activeEvents) {
            event.resume();
        }
    }
    }

    /**
     * Tracks which events have started and which have concluded
     */
    public class ICMonEventManager {
        public ICMonEventManager() {}
        public void RegisterEventAction(ICMonEvent event) {
            newEvents.add(event); // startedList
        }
        public void UnregisterEventAction(ICMonEvent event) {
            completedEvent.add(event);
        }
    }
}

